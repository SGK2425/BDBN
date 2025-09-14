package com.quantum.steps.api.bos.filterInterceptors.requestFilters;

import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpResponse;
import net.lightbody.bmp.filters.RequestFilter;
import net.lightbody.bmp.util.HttpMessageContents;
import net.lightbody.bmp.util.HttpMessageInfo;

public class RequestFilterBase implements RequestFilter {
    @Override
    public HttpResponse filterRequest(HttpRequest request, HttpMessageContents contents, HttpMessageInfo messageInfo) {
        if (true) {
            contents.setTextContents("This message body will appear in all responses!");
        }
        // return HttpResponse object
        return null;
    }
}