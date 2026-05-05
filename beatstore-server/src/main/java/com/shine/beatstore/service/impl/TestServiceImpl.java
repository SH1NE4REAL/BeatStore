package com.shine.beatstore.service.impl;

import com.shine.beatstore.service.TestService;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class TestServiceImpl implements TestService {

    @Override
    public String ping() {
        return "BeatStore is running from Service";
    }
}
