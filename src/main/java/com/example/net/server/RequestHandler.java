package com.example.net.server;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.util.CharsetUtil;

public class RequestHandler {
    private final ErrorHandlingModule errorHandlingModule = new ErrorHandlingModule();

    public void handleRequest(ChannelHandlerContext ctx, FullHttpRequest req) {
        if (req == null) {
            errorHandlingModule.handleInvalidRequest(ctx);
            return;
        }

        String response = "Hello, World!
";
        ByteBuf content = Unpooled.copiedBuffer(response, CharsetUtil.UTF_8);
        HttpResponse res = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, HttpResponseStatus.OK, content);
        ctx.writeAndFlush(res);
    }
}