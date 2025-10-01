package com.sky.sign;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class IceCandidateMessage {
    private String userid;
    private IceCandidate candidate;


}

