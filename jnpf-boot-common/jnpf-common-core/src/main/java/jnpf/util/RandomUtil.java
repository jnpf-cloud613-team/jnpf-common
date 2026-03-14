package jnpf.util;

import com.github.yitter.contract.IdGeneratorOptions;
import com.github.yitter.idgen.YitIdHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

/**
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/16 8:54
 */
@Slf4j
@Component
public class RandomUtil {

    RandomUtil() {
    }

    private static final Long PARSES = 0L;

    private static final SecureRandom rand = new SecureRandom();

    static {
        if (YitIdHelper.getIdGenInstance() == null) {
            IdGeneratorOptions options = new IdGeneratorOptions((short) 1);
            YitIdHelper.setIdGenerator(options);
        }
    }

    /**
     * 生成主键id
     *
     * @return
     */
    public static String uuId() {
        long newId = YitIdHelper.nextId();
        return newId + "";
    }

    /**
     * 生成6位数随机英文
     *
     * @return
     */
    public static String enUuId() {
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            //你想生bai成几个字符的，du就把3改成zhi几，dao如果改成１,那就生成一个1653随机字母．
            str.append(rand.nextDouble() * 26 + 'a');
        }
        return str.toString();
    }

    /**
     * 生成排序编码
     *
     * @return
     */
    public static Long parses() {
        return PARSES;
    }

    /**
     * 生成短信验证码
     *
     * @return
     */
    public static String getRandomCode() {
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            int ran = rand.nextInt(10);
            code.append(ran);
        }
        return code.toString();
    }

}
