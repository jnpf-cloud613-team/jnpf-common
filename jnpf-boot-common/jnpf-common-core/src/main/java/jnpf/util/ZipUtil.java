package jnpf.util;

import lombok.Cleanup;
import net.lingala.zip4j.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.CompressionLevel;
import net.lingala.zip4j.model.enums.CompressionMethod;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class ZipUtil {

	ZipUtil(){}

	/**
	 * 压缩文件
	 * @param zipFilePath zip文件
	 * @param filePath  文件路径
	 * @param newFileName 在zip中的文件名称
	 * @throws ZipException
	 */
	public static void fileAddToZip(String zipFilePath, String filePath, String newFileName) throws IOException {
		@Cleanup ZipFile zipFile = new ZipFile(new File(zipFilePath));
		ZipParameters zipParameters = new ZipParameters();
		zipParameters.setCompressionMethod(CompressionMethod.DEFLATE); //设置压缩方法
		zipParameters.setCompressionLevel(CompressionLevel.NORMAL); ////设置压缩级别
		zipParameters.setFileNameInZip(newFileName);
		zipFile.addFile(filePath, zipParameters);
	}

	/**
	 * 压缩文件
	 * @param zipFilePath zip文件
	 * @param inputStream  文件输入流
	 * @param newFileName 在zip中的文件名称
	 * @throws ZipException
	 */
	public static void fileAddToZip(String zipFilePath, InputStream inputStream, String newFileName) throws IOException {
		@Cleanup ZipFile zipFile = new ZipFile(new File(zipFilePath));
		ZipParameters zipParameters = new ZipParameters();
		zipParameters.setCompressionMethod(CompressionMethod.DEFLATE); //设置压缩方法
		zipParameters.setCompressionLevel(CompressionLevel.NORMAL); ////设置压缩级别
		zipParameters.setFileNameInZip(newFileName);
		zipFile.addStream(inputStream, zipParameters);
	}

}
