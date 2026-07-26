package com.tanvi.docmindai.controller;

import com.tanvi.docmindai.dto.SummaryResponse;
import com.tanvi.docmindai.service.SummaryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/summary")
public class SummaryController {

    private final SummaryService summaryService;

    public SummaryController(SummaryService summaryService) {
        this.summaryService = summaryService;
    }

    @PostMapping("/{id}")
    public SummaryResponse summarize(@PathVariable Long id) {

        String summary = summaryService.summarizeDocument(id);

        return new SummaryResponse(summary);
    }
}
