package jnpf.util;

import jnpf.constant.MsgCode;
import jnpf.exception.DataException;
import org.apache.commons.lang3.StringUtils;
import org.apache.tika.Tika;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.multipart.MultipartResolver;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/16 10:57
 */
public class UpUtil {

    UpUtil() {
    }

    private static Tika tika = new Tika();

    /**
     * 获取上传文件
     */
    public static List<MultipartFile> getFileAll() {
        MultipartResolver resolver = new StandardServletMultipartResolver();
        MultipartHttpServletRequest mRequest = resolver.resolveMultipart(ServletUtil.getRequest());
        Map<String, MultipartFile> fileMap = mRequest.getFileMap();
        List<MultipartFile> list = new ArrayList<>();
        for (Map.Entry<String, MultipartFile> map : fileMap.entrySet()) {
            list.add(map.getValue());
        }
        return list;
    }

    /**
     * 获取文件大小
     */
    public static long getFileSize(MultipartFile multipartFile) {
        return multipartFile.getSize();
    }

    /**
     * 获取文件类型
     */
    public static String getFileType(MultipartFile multipartFile) {
        if (multipartFile == null) {
            return "";
        }
        String name = multipartFile.getOriginalFilename();
        if (StringUtils.isEmpty(name)) {
            return "";
        }
        return getFileType(name);
    }

    /**
     * 获取文件类型
     */
    public static String getFileType(String fileName) {
        if (StringUtils.isEmpty(fileName) || !fileName.contains(".")) {
            return "";
        }
        return fileName.substring(fileName.lastIndexOf(".") + 1);
    }

    /**
     * 获取文件MIME
     */
    public static String getFileMIME(MultipartFile multipartFile) {
        String mime = "";
        if (multipartFile.getContentType() == null) {
            if (StringUtil.isNotEmpty(multipartFile.getOriginalFilename())) {
                try {
                    mime = getFileMIME(multipartFile.getOriginalFilename());
                } catch (Exception e) {
                    e.getStackTrace();
                }
            }
            if (StringUtil.isEmpty(mime)) {
                try {
                    return getFileMIME(multipartFile.getInputStream());
                } catch (Exception e) {
                    e.getStackTrace();
                }
            }
        } else {
            return multipartFile.getContentType();
        }
        return mime;
    }

    /**
     * 获取文件MIME
     */
    public static String getFileMIME(InputStream in) {
        if (in != null) {
            try {
                return tika.detect(in);
            } catch (Exception e) {
                e.getStackTrace();
            }
        }
        return "";
    }

    /**
     * 获取文件MIME
     */
    public static String getFileMIME(File file) {
        String mime = "";
        if (file != null && file.exists()) {
            String fileName = file.getName();
            mime = getFileMIME(fileName);
            if (StringUtil.isEmpty(mime)) {
                try {
                    return tika.detect(file);
                } catch (Exception e) {
                    e.getStackTrace();
                }
            }
        }
        return mime;
    }


    /**
     * 获取文件MIME
     */
    public static String getFileMIME(String fileName) {
        if (StringUtil.isNotEmpty(fileName)) {
            try {
                return tika.detect(fileName);
            } catch (Exception e) {
                e.getStackTrace();
            }
        }
        return "";
    }

    /**
     * 上传文件
     */
    public static String upLoad(MultipartFile file) {
        if (file.isEmpty()) {
            throw new DataException(MsgCode.FA032.get());
        }
        String fileName = file.getOriginalFilename();
        Date date = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
        String time = formatter.format(date);
        String uuidFileName = time + "_" + RandomUtil.uuId() + "@" + fileName;
        File dest = new File(XSSEscape.escapePath(uuidFileName));
        if (!dest.getParentFile().exists()) {
            dest.getParentFile().mkdir();
        }
        try {
            file.transferTo(dest);
            return uuidFileName;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

}
