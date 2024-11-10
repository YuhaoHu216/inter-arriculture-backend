package com.interagriculture.utils;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.interagriculture.common.Constants;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.concurrent.TimeUnit;

/**
 * @author 11 2024/11/9
 */
public class CacheContainerUtil {
     private static Cache<String, String> cacheContainerCheckCode;
     private static Cache<String,String> cacheContainerSession;

     public static void putCheckCode(String key,String value){
          newCacheContainerCheckCode();
          cacheContainerCheckCode.put(key,value);
     }
     public static void removeCheckCode(String key){
          newCacheContainerCheckCode();
          cacheContainerCheckCode.invalidate(key);
     }
     public static String getCheckCode(String key){
          newCacheContainerCheckCode();
          return cacheContainerCheckCode.getIfPresent(key);
     }

     public static void putSession(String key,String value){
          newCacheContainerSession();
          cacheContainerSession.put(key,value);
     }
     public static void removeSession(String key){
          newCacheContainerSession();
          cacheContainerSession.invalidate(key);
     }
     public static String getSession(String key){
          newCacheContainerSession();
          return cacheContainerSession.getIfPresent(key);
     }

     public static boolean isEmpty(String key){
          newCacheContainerSession();
          if(cacheContainerSession.getIfPresent(key)==null){
               return true;
          }
          return false;
     }

     public static void newCacheContainerCheckCode(){
          if(cacheContainerCheckCode == null){
               cacheContainerCheckCode =
                       CacheBuilder.newBuilder().expireAfterWrite(Constants.一分钟*5, TimeUnit.MINUTES).build();
          }
     }
     public static void newCacheContainerSession(){
          if(cacheContainerSession == null){
               cacheContainerSession =
                       CacheBuilder.newBuilder().expireAfterWrite(Constants.一分钟*5, TimeUnit.MINUTES).build();
          }
     }



}
