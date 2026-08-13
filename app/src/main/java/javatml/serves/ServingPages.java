package javatml.serves;

import javatml.core.Page;

public interface ServingPages extends Runnable{
    void append(String path, Page page);
}
