package com.sky.controller.user;

import com.sky.constant.JwtClaimsConstant;
import com.sky.dto.CollectionsAddDTO;
import com.sky.dto.UserLoginDTO;
import com.sky.dto.VideoAddDTO;
import com.sky.entity.Collections;
import com.sky.entity.Type;
import com.sky.entity.Users;
import com.sky.mapper.UserMapper;
import com.sky.properties.JwtProperties;
import com.sky.result.Result;
import com.sky.service.UserService;
import com.sky.utils.JwtUtil;
import com.sky.vo.*;

import io.netty.util.concurrent.SucceededFuture;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.apache.xmlbeans.impl.xb.xsdschema.TotalDigitsDocument;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@CrossOrigin
@RequestMapping("/api/video/user/user")
public class UserController {
    @Autowired
    UserService userService;
    @Autowired
    private UserMapper userMapper;

    /**
     * 注册
     * @param
     * @return
     */
    @ApiOperation("用户注册")
    @PostMapping("/register")
    public Result<String> login(@RequestBody Users user ) {
        log.info("用户注册：{}",user);
        Users user1=userService.regiter(user);
        if(user1!=null){
            return Result.error("用户已经存在");
        }
        return Result.success("注册成功");
    }

    /**
     * 登录
     * @param
     * @return
     */
    @Autowired
    JwtProperties jwtProperties;


    @ApiOperation("用户学生登录")
    @PostMapping("/login")
    public Result<UserLoginVO> login(@RequestBody UserLoginDTO userLoginDTO) {
        log.info("用户登录：{}",userLoginDTO);

        Users user = userService.login(userLoginDTO);

        //登录成功后，生成jwt令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.USER_ID, user.getId());
        val token = JwtUtil.createJWT(
                jwtProperties.getUserSecretKey(),
                jwtProperties.getUserTtl(),
                claims);

        UserLoginVO studentLoginVO = UserLoginVO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .sex(user.getSex())
                .nickName(user.getNickName())
                .avatar(user.getAvatar())
                .token(token)
                .build();

        return Result.success(studentLoginVO);
    }
    /**
     * 合集模块
     */
    @ApiOperation("用户创建合集")
    @PostMapping("/addCollection")
    public Result<String> addCollection(@RequestBody CollectionsAddDTO collectionsAddDTO) {
        log.info("添加的合集为{}",collectionsAddDTO);
        //查询是否为重复名称了
        Collections collections1=userMapper.selectCollectionByName(collectionsAddDTO);
        //不是
        if(collections1==null)
        {
            log.info("收费情况：{}",collectionsAddDTO.getIsPaid());
            //收费
            if(collectionsAddDTO.getIsPaid())
            {
                //收费
                userMapper.insertCollectionsPaid(collectionsAddDTO);

            }else{
                //不收费
                userMapper.insertCollectionsUPaid(collectionsAddDTO);
            }
            return Result.success("添加成功");
        }
        //重复了
        return Result.error("已经有同名称的课程了哦");
    }

    @ApiOperation("用户创建合集")
    @GetMapping("/getMineCollection/{id}")
    public Result<List<Collections>> getMineCollection(@PathVariable Integer id) {
        log.info("用户{}查询自己有的课程",id);
        List<Collections> collections= userMapper.getMineCollection(id);
        return Result.success(collections);
    }

    //获取所有类型
    @ApiOperation("用户获取所有集合类型")
    @GetMapping("/getCollectionTypes")
    public Result<List<Type>> getCollectionTypes() {
        log.info("用户正在获取整个的集合类型");
        List<Type> types= userMapper.getAllCollectionType();
        log.info("查询结果:{}",types);
        return Result.success(types);
    }

    @ApiOperation("用户分页查询合集")
    @GetMapping("/getCollectionAndAuthor")
    public Result<CollectionAndAuthorVO> getCollectionByPage(
            @RequestParam  Integer page,
            @RequestParam  Integer pageSize,
            @RequestParam String courseType,
            @RequestParam String searchQuery) {
            log.info("页码：{},页大小:{},课程类型:{},查询名称关键字:{}",page,pageSize,courseType,searchQuery);
            int offset = (page - 1) * pageSize;
            //是否收费的筛选
            if(courseType.equals("all")){

                // 判断名称搜索是否为空,同时将字符串空格先去除
                if (searchQuery.trim().isEmpty()) {
                    Long total = userMapper.getTotal();
                    log.info("总数量:{}",total);
                    // 如果搜索关键字为空，则返回所有数据
                    List<CollectionAndAuthorListVO> list=userMapper.getCollectionAndAuthor(offset,pageSize);
                    log.info("查询结果:{}",list);
                    CollectionAndAuthorVO collectionAndAuthorVO = CollectionAndAuthorVO.builder()
                            .total(total)
                            .listVOList(list)
                            .build();
                    return Result.success(collectionAndAuthorVO);

                } else {
                    Long total = userMapper.getTotalBySearchQuery(searchQuery);
                    log.info("总数量:{}",total);
                    List<CollectionAndAuthorListVO> list=userMapper.getCollectionAndAuthorSearchQuery(offset,pageSize,searchQuery);
                    log.info("查询结果:{}",list);
                    CollectionAndAuthorVO collectionAndAuthorVO = CollectionAndAuthorVO.builder()
                            .total(total)
                            .listVOList(list)
                            .build();
                    return Result.success(collectionAndAuthorVO);
                }
            }else{
                Boolean paid=false;
                if(courseType.equals("paid")){
                    paid=true;
                }else if(courseType.equals("free")){
                    paid=false;
                }

                // 判断名称搜索是否为空,同时将字符串空格先去除
                if (searchQuery.trim().isEmpty()) {
                    Long total = userMapper.getTotalPaid(paid);
                    log.info("总数量:{}",total);
                    // 如果搜索关键字为空，则返回所有数据
                    List<CollectionAndAuthorListVO> list=userMapper.getCollectionAndAuthorPaid(offset,pageSize,paid);
                    log.info("查询结果:{}",list);
                    CollectionAndAuthorVO collectionAndAuthorVO = CollectionAndAuthorVO.builder()
                            .total(total)
                            .listVOList(list)
                            .build();
                    return Result.success(collectionAndAuthorVO);

                } else {
                    Long total = userMapper.getTotalBySearchQueryPaid(searchQuery,paid);
                    log.info("总数量:{}",total);
                    List<CollectionAndAuthorListVO> list=userMapper.getCollectionAndAuthorSearchQueryPaid(offset,pageSize,searchQuery,paid);
                    log.info("查询结果:{}",list);
                    CollectionAndAuthorVO collectionAndAuthorVO = CollectionAndAuthorVO.builder()
                            .total(total)
                            .listVOList(list)
                            .build();
                    return Result.success(collectionAndAuthorVO);
                }
            }
    }

    /**
     * 视频模块
     */
    @ApiOperation("用户合集视频模块")
    @PostMapping("/addVideo")
    public Result<String> addVideo(@RequestBody VideoAddDTO videoAddDTO ) {
        log.info("添加{}",videoAddDTO);
        Long total=userMapper.getTotalVideo(videoAddDTO.getCollectionId());
        videoAddDTO.setOrdervideo(total+1);
        userMapper.insertVideo(videoAddDTO);
        return Result.success("发布成功");
    }
    /**
     * 课程和视频模块
     */
    //获取视频和课程信息
    @ApiOperation("用户获取课程和视频信息")
    @GetMapping("/getCollectionAndVideo/{id}")
    public Result<CollectionAndVideoVO> getCollectionAndVideo(@PathVariable Integer id) {
        log.info("用户查询课程id为:{}的课程",id);

        List<CollectionAndVideoOfVideoVO> list=userMapper.getCollectionAndVideo(id);
        log.info("查询结果:{}",list);
        CollectionAndVideoVO collectionAndVideoVO = userMapper.getCollectionAndVideoAll(id);
        collectionAndVideoVO.setVideoVOList(list);
        return Result.success(collectionAndVideoVO);
    }


    @ApiOperation("通过ID获取用户合集视频")
    @GetMapping("/getCoursesById")
    public Result<CollectionByIDVO> getCoursesById(
            @RequestParam  Integer userId,
            @RequestParam  Integer page,
            @RequestParam  Integer pageSize) {
        log.info("用户查询课程id为:{}的课程,第{}页,每页{}条 ", userId, page, pageSize);
        Integer font=(page-1)*pageSize;
        // 调用服务层的分页查询方法
        List<CollectionByIDListVO1> pageResult = userMapper.getCoursesByUserIdWithPagination(userId, font, pageSize);
        log.info("查询结果:{}",pageResult);
        Long total = userMapper.getTotalById(userId);
        log.info("总数量: {}", total);
        CollectionByIDVO collectionByIDVO=CollectionByIDVO.builder()
                .total(total)
                .listVOList(pageResult)
                .build();

        log.info("获取的合集为：{}",collectionByIDVO);
        return Result.success(collectionByIDVO);

    }


    @ApiOperation("更新用户的课程信息(不包含视频)")
    @PostMapping("/updateCourse")
    public Result<String> updateCourse(@RequestBody Collections collections) {
        log.info("更新课程信息:{}",collections);
        //收费
        if(collections.getIsPaid()){
            userMapper.upDateCollectionIsPaid(collections);
        }else {
            userMapper.upDateCollectionNoPaid(collections);
        }
        return Result.success("更新成功!");
    }

    @ApiOperation("获取用户视频信息")
    @GetMapping("/getCourseVideos/{id}")
    public Result<List<getCourseVideoVO>>  getCourseVideos(@PathVariable Integer id) {
        log.info("获取课程:{}的视频信息",id);
        List<getCourseVideoVO> videoVOList= userMapper.getCourseVideos(id);
        return Result.success(videoVOList);

    }

    @ApiOperation("更新用户视频顺序")
    @PostMapping("/updateVideoOrder")
    public Result<String>  updateVideoOrder(@RequestBody List<getCourseVideoVO> getCourseVideoVOs) {
        log.info("要排序的顺序:{}",getCourseVideoVOs);
        getCourseVideoVOs.forEach(getCourseVideoVO -> {
            userMapper.updateVideoOrder(getCourseVideoVO);
        });
        return Result.success("排序成功");

    }


    @ApiOperation("删除用户视频")
    @GetMapping("/deleteVideo")
    public Result<String>  deleteVideo(@RequestParam Integer id) {
        log.info("要删除的video:{}",id);
        userMapper.deleteVideo(id);
        return Result.success("删除成功");

    }


    @ApiOperation("删除课程")
    @GetMapping("/deleteCourse/{id}")
    public Result<String>  deleteCourse(@PathVariable Integer id) {
        log.info("要删除的课程:{}",id);
        //删除课程的所有视频
        userMapper.deleteCourseVideos(id);
        //删除课程
        userMapper.deleteCourse(id);
        return Result.success("删除成功");

    }

    @ApiOperation("获取最近创作课程")
    @GetMapping("/getRecentCourses/{id}")
    public Result<List<Collections>>  getRecentCourses(@PathVariable Integer id) {
        log.info("要查询的用户是:{}",id);
        List<Collections> list=userMapper.getRecentCourses(id);
        return Result.success(list);

    }


    @ApiOperation("获取精品课程")
    @GetMapping("/getExcellectCourses/{id}")
    public Result<List<Collections>>  getExcellectCourses(@PathVariable Integer id) {
        log.info("要查询的用户是:{}",id);
        List<Collections> list=userMapper.getExcellectCourses();
        return Result.success(list);

    }

}
