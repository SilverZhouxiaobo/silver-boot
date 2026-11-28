package cn.silver.module.demo.controller;

import cn.silver.framework.openapi.model.Result;
import cn.silver.framework.websocket.dto.WebSocketMessageDto;
import cn.silver.framework.websocket.utils.WebSocketUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * WebSocket 演示案例
 *
 * @author zendwang
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/demo/websocket")
@Slf4j
public class WeSocketController {

    /**
     * 发布消息
     *
     * @param dto 发送内容
     */
    @GetMapping("/send")
    public Result<Void> send(WebSocketMessageDto dto) {
        WebSocketUtils.publishMessage(dto);
        return Result.ok("操作成功");
    }
}
