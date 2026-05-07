package et.gov.atlas.question_service.controller;

;
import et.gov.atlas.question_service.model.Question;
import et.gov.atlas.question_service.model.QuestionWrapper;
import et.gov.atlas.question_service.model.QuizResponse;
import et.gov.atlas.question_service.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @Autowired
    Environment environment;

    @GetMapping("/allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions(){
        return questionService.getAllQuestions();
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category){
        return questionService.getQuestionsByCategory(category);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question){
        return questionService.addQuestion(question);
    }

    @GetMapping("/generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz
            (@RequestParam String categoryName, @RequestParam Integer numQuestions ){
        return questionService.getQuestionsForQuiz(categoryName, numQuestions);
    }

    @PostMapping("/getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(
            @RequestBody List<Integer> questionIds){
        System.out.println(environment.getProperty("local.server.port"));
        return questionService.getQuestionsFromId(questionIds);
    }

    @PostMapping("/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<QuizResponse> responses)
    {
        return questionService.getScore(responses);
    }

    @PostMapping("/getPercentage")
    public ResponseEntity<Double> getPercentage(@RequestBody List<QuizResponse> responses) {

        int score = questionService.getScore(responses).getBody();
        int total = responses.size();

        double percentage = ((double) score / total) * 100;

        return new ResponseEntity<>(percentage, HttpStatus.OK);
    }

    //generate()
    //getQuestions(questionId)
    //getScore()
}
