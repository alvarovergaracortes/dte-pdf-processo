package com.alvaro;

import com.alvaro.config.AppConfig;
import com.alvaro.monitor.FolderWatcher;

public class Main {
    public static void main(String[] args) {
    	//System.out.println("JNA path: " + System.getProperty("jna.library.path"));
    	//System.out.println("LD path: " + System.getenv("LD_LIBRARY_PATH"));
        String folderPath = AppConfig.get("folder.to.watch");
        Thread watcherThread = new Thread(new FolderWatcher(folderPath));
        watcherThread.start();
    }
}