package jnpf.util.wxutil.mp.aes;

@SuppressWarnings("serial")
public class AesException extends Exception {

	public static final int VALIDATESIGNATUREERROR = -40001;
	public static final int PARSEXMLERROR = -40002;
	public static final int COMPUTESIGNATUREERROR = -40003;
	public static final int ILLEGALAESKEY = -40004;
	public static final int VALIDATEAPPIDERROR = -40005;
	public static final int ENCRYPTAESERROR = -40006;
	public static final int DECRYPTAESERROR = -40007;
	public static final int ILLEGALBUFFER = -40008;

	private static String getMessage(int code) {
		switch (code) {
		case VALIDATESIGNATUREERROR:
			return "签名验证错误";
		case PARSEXMLERROR:
			return "xml解析失败";
		case COMPUTESIGNATUREERROR:
			return "sha加密生成签名失败";
		case ILLEGALAESKEY:
			return "SymmetricKey非法";
		case VALIDATEAPPIDERROR:
			return "appid校验失败";
		case ENCRYPTAESERROR:
			return "aes加密失败";
		case DECRYPTAESERROR:
			return "aes解密失败";
		case ILLEGALBUFFER:
			return "解密后得到的buffer非法";
		default:
			return null; // cannot be
		}
	}

	AesException(int code) {
		super(getMessage(code));
	}

}
