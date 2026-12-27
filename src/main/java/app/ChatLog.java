package app;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
public class ChatLog {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(length=8000) public String question;
 @Column(length=16000) public String answer;
 public Instant createdAt;
 public ChatLog(){}
 public ChatLog(String q,String a){question=q;answer=a;createdAt=Instant.now();}
}
