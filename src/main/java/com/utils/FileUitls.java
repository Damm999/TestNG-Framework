package com.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileUitls {

	/**
	 * Method to create new reports folder
	 * @param folderName
	 * @return
	 */
	public static String getReportsFolderPath(String folderName) {
		Path path = Path.of("reports", folderName).toAbsolutePath();
		try { Files.createDirectories(path); }
		catch (IOException e) { throw new IllegalStateException("Cannot create report directory " + path, e); }
		return path.toString();
	}
}
