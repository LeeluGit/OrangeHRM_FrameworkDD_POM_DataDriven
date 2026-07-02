package UtilityPack;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Utility {
	public static Object fetchPropertyValue(String key) throws IOException
	{
		FileInputStream file = new FileInputStream("D:\\Eclipse_Java\\OrangeHRM_FrameworkDD_POM_DataDriven\\src\\main\\java\\ConfigProperties\\Config.Properties");
		Properties property = new Properties() ;
		property.load(file);
		return property.get(key);
		
		
	}
	public static String fetchLocatorValue(String key) throws IOException
	{
		FileInputStream file = new FileInputStream("D:\\Eclipse_Java\\OrangeHRM_FrameworkDD_POM_DataDriven\\src\\main\\java\\ConfigProperties\\Elements.Properties");
		Properties property = new Properties() ;
		property.load(file);
		return property.get(key).toString();
		
		
	}

}
