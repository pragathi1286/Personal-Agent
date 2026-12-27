package app;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ChatLogRepository extends JpaRepository<ChatLog,Long> {}
