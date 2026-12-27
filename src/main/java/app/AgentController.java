package app;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.http.*;
import java.util.*;
@RestController
@RequestMapping("/api")
public class AgentController {
 private final RestClient ai=RestClient.builder().baseUrl("http://127.0.0.1:8000").build();
 private final ChatLogRepository logs;
 public AgentController(ChatLogRepository logs){this.logs=logs;}
 @SuppressWarnings("unchecked")
 private Map<String,Object> call(String path, Map<String,Object> body){
  return ai.post().uri(path).body(body).retrieve().body(Map.class);
 }
 @GetMapping("/memories") public Object memories(){return ai.get().uri("/memories").retrieve().body(Object.class);}
 @PostMapping("/memories") public Object save(@RequestBody Map<String,Object> body){return call("/memories",body);}
 @DeleteMapping("/memories/{id}") public Object delete(@PathVariable int id){return ai.delete().uri("/memories/"+id).retrieve().body(Object.class);}
 @PostMapping("/chat") public Object chat(@RequestBody Map<String,Object> body){
  String q=String.valueOf(body.getOrDefault("message", ""));
  if(q.isBlank() || q.length()>4000) throw new IllegalArgumentException("Enter a question under 4000 characters.");
  Map<String,Object> result=call("/chat",body);
  logs.save(new ChatLog(q,String.valueOf(result.get("answer"))));
  return result;
 }
 @ExceptionHandler({RestClientException.class,IllegalArgumentException.class})
 public ResponseEntity<Map<String,String>> error(Exception e){return ResponseEntity.status(e instanceof IllegalArgumentException?400:503).body(Map.of("error",e instanceof IllegalArgumentException?e.getMessage():"AI service unavailable or request rejected. Check the Python terminal."));}
}
