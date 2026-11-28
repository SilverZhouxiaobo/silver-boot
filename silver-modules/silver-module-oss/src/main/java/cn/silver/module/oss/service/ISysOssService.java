package cn.silver.module.oss.service;

import cn.silver.framework.mybatis.page.PageQuery;
import cn.silver.framework.mybatis.page.TableDataInfo;
import cn.silver.framework.openapi.model.ResultPage;
import cn.silver.module.oss.param.SysOssBo;
import cn.silver.module.oss.model.SysOssVo;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

/**
 * 文件上传 服务层
 *
 * @author Lion Li
 */
public interface ISysOssService {

    ResultPage<SysOssVo> queryPageList(SysOssBo sysOss, PageQuery pageQuery);

    List<SysOssVo> listByIds(Collection<String> ossIds);

    SysOssVo getById(String ossId);

    SysOssVo upload(MultipartFile file);

    SysOssVo upload(File file);

    void download(String ossId, HttpServletResponse response) throws IOException;

    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

}
