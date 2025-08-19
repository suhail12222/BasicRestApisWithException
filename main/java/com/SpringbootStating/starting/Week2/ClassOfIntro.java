package com.SpringbootStating.starting.Week2;

public class ClassOfIntro {
}
/**
 * intro to mvc artitecture
 * tom cat servelt disptatecher
 * ====================================
 * client -> server-> controller -> services-> repository ->database ->
 * client ->hits http request in html format  to server like tomcat then tomcat passes the request to the dispatcher server that checks and finds the controller method that is mapped to the request url.
 * controller posses differen methods that are mapped to different urls and each method is responsible for handling a special request.
 * example getMapping("/hello")is the method that handles the request from the client when the url is /hello.
 * postMapping("/hello")is the method that handles the request from the client when the url is /hello and the request method is possible post.
 *
 * so we can build the project as follows
 * create controller pkg
 * create dto pkg
 * creeate service pkg
 * create repository pkg
 * create model pkg
 * create exception pkg
 * create config pkg
 *
 * =========================================
 * important point message write is like converting the dto into json or html format for the client to understand.
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 * */