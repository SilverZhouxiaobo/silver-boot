package cn.silver.framework.oss.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data

public class FileSummary implements Serializable {
    private static final long serialVersionUID = 1L;

    private String bucketName;
    private String fileName;
    private String signature;
    private String contentType;
    private long size;
    private Date lastModified;
}
