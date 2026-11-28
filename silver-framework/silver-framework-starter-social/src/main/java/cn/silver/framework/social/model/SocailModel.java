package cn.silver.framework.social.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SocailModel implements Serializable {

    private String source;
    private String code;
    private String state;
}
