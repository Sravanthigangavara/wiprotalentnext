package app;

import java.util.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.server.ResponseStatusException;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock
    StudentRepo r;
    @Mock
    KafkaTemplate<String, String> k;
    @InjectMocks
    StudentService s;

    @Test
    void add() {
        Student x = new Student();
        when(r.save(x)).thenReturn(x);
        assertSame(x, s.add(x));
        verify(r).save(x);
    }

    @Test
    void get() {
        Student x = new Student();
        when(r.findById(1)).thenReturn(Optional.of(x));
        assertSame(x, s.get(1));
    }

    @Test
    void missing() {
        when(r.findById(9)).thenReturn(Optional.empty());
        assertThrows(ResponseStatusException.class, () -> s.get(9));
    }

    @Test
    void del() {
        Student x = new Student();
        when(r.findById(1)).thenReturn(Optional.of(x));
        s.del(1);
        verify(r).delete(x);
    }
}
