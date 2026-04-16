package com.example;

import org.junit.platform.suite.api.*;

@Suite
@SelectPackages("com.example")
@IncludeTags({"fast", "integration", "slow"})
public class TestSuites {
}