package com.knmodicollege.collegemanagementt.collegemanagementt;

import com.knmodicollege.collegemanagementt.collegemanagementt.util.DataBaseUtil;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	//
        DataBaseUtil.establishConnection();
        DataBaseUtil.closeConnection();
        System.out.println("Connection done!"
        		+ "sdjfhjhfkhkhfkjhkfhakd");
          
        
    }
}
