package com.example.mahkama.courtmanagementsystem.Controller;



import com.example.mahkama.courtmanagementsystem.Model.Judge;
import com.example.mahkama.courtmanagementsystem.Repository.JudgeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/judges")
public class JudgeController {
    private final JudgeRepository judgeRepository;

    public JudgeController(JudgeRepository judgeRepository) {
        this.judgeRepository = judgeRepository;
    }

    // CREATE
    @PostMapping
    public Judge createJudge(@RequestBody Judge judge) {
        return judgeRepository.save(judge);
    }

    // READ - All
    @GetMapping
    public List<Judge> getAllJudges() {
        return judgeRepository.findAll();
    }

    // READ - One
    @GetMapping("/{id}")
    public Judge getJudgeById(@PathVariable Long id) {
        return judgeRepository.findById(id).orElse(null);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Judge updateJudge(@PathVariable Long id, @RequestBody Judge updatedJudge) {
        return judgeRepository.findById(id).map(judge -> {
            judge.setName(updatedJudge.getName());
            judge.setCourtName(updatedJudge.getCourtName());
            judge.setYearsOfExperience(updatedJudge.getYearsOfExperience());
            return judgeRepository.save(judge);
        }).orElse(null);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteJudge(@PathVariable Long id) {
        if (judgeRepository.existsById(id)) {
            judgeRepository.deleteById(id);
            return "Judge deleted successfully!";
        }
        return "Judge not found!";
    }
}

