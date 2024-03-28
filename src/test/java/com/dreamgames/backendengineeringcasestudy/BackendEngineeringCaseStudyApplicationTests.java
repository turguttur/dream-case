package com.dreamgames.backendengineeringcasestudy;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

@SpringBootTest(classes = {BackendEngineeringCaseStudyApplicationTests.class})
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class BackendEngineeringCaseStudyApplicationTests {

    @Test
    void contextLoads() {
    }

}
