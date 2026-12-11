package com.example.demo.controller;

import com.example.demo.model.DapAn;
import com.example.demo.model.InteractiveLab;
import com.example.demo.repository.DapAnRepository;
import com.example.demo.repository.InteractiveLabRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ApiInteractiveController {

    private final DapAnRepository dapAnRepo;
    private final InteractiveLabRepository labRepo;

    public ApiInteractiveController(DapAnRepository dapAnRepo, InteractiveLabRepository labRepo) {
        this.dapAnRepo = dapAnRepo;
        this.labRepo = labRepo;
    }

    @PostMapping("/quiz/check")
    public ResponseEntity<Map<String, Object>> checkQuiz(@RequestBody(required = false) Map<String, Object> payload) {
        Map<String, Object> res = new HashMap<>();
        if (payload == null || payload.get("maDA") == null) {
            res.put("ok", false);
            res.put("message", "Thiếu mã đáp án (maDA)");
            return ResponseEntity.ok(res);
        }

        Integer maDA;
        try {
            maDA = Integer.valueOf(payload.get("maDA").toString());
        } catch (NumberFormatException e) {
            res.put("ok", false);
            res.put("message", "Mã đáp án không hợp lệ");
            return ResponseEntity.ok(res);
        }

        Optional<DapAn> opt = dapAnRepo.findById(maDA);
        if (opt.isEmpty()) {
            res.put("ok", false);
            res.put("message", "Không tìm thấy đáp án với mã " + maDA);
            return ResponseEntity.ok(res);
        }

        DapAn da = opt.get();
        boolean correct = Boolean.TRUE.equals(da.getIsCorrect());
        res.put("ok", true);
        res.put("correct", correct);
        res.put("explanation", da.getTracNghiem() != null ? da.getTracNghiem().getLoiGiaiThich() : "");
        return ResponseEntity.ok(res);
    }

    @PostMapping("/lab/check")
    public ResponseEntity<Map<String, Object>> checkLab(@RequestBody(required = false) Map<String, Object> payload) {
        Map<String, Object> res = new HashMap<>();
        if (payload == null || payload.get("maTH") == null) {
            res.put("ok", false);
            res.put("message", "Thiếu mã thực hành (maTH)");
            return ResponseEntity.ok(res);
        }

        Integer maTH;
        try {
            maTH = Integer.valueOf(payload.get("maTH").toString());
        } catch (NumberFormatException e) {
            res.put("ok", false);
            res.put("message", "Mã thực hành không hợp lệ");
            return ResponseEntity.ok(res);
        }

        Optional<InteractiveLab> opt = labRepo.findById(maTH);
        if (opt.isEmpty()) {
            res.put("ok", false);
            res.put("message", "Không tìm thấy bài thực hành với mã " + maTH);
            return ResponseEntity.ok(res);
        }

        InteractiveLab lab = opt.get();
        String userAnswer = payload.get("answer") != null ? payload.get("answer").toString() : "";
        String expected = lab.getTrangThaiDung() != null ? lab.getTrangThaiDung() : "";

        String normUser = userAnswer.replaceAll("\\s+", " ").trim();
        String normExpected = expected.replaceAll("\\s+", " ").trim();

        boolean correct = !normExpected.isEmpty() && normUser.equalsIgnoreCase(normExpected);
        res.put("ok", true);
        res.put("correct", correct);
        res.put("hint", lab.getGoiY());
        res.put("message", correct ? "Chính xác! Bạn đã hoàn thành bài thực hành." : "Chưa chính xác, hãy kiểm tra lại cú pháp hoặc xem gợi ý.");
        return ResponseEntity.ok(res);
    }
}
