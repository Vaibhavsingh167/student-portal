// src/main/java/com/example/listener/StartupListener.java
package com.example.listener;

import com.example.store.StudentStore;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class StartupListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        StudentStore.initSampleData();
        System.out.println("StudentStore initialized with sample data.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // nothing to do here
    }
}
