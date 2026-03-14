package jnpf.util.wxutil;

/**
 * 多媒体文件类型
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/16 10:53
 */
public enum MediaFileType {
	/**
	 * 图文
	 */
	NEWS("news"),
	/**
	 * 图片
	 */
	IMAGE("image"),
	/**
	 * 语音
	 */
	VOICE("voice"),
	/**
	 * 视频
	 */
	VIDEO("video"),
	/**
	 * 缩略图
	 */
	THUMB("thumb"),
	/**
	 * 文件
	 */
	FILE("file");

	private String message;

	MediaFileType(String message) {
	     this.message = message;
	}

	public String getMessage() {
		return message;
	}

}
