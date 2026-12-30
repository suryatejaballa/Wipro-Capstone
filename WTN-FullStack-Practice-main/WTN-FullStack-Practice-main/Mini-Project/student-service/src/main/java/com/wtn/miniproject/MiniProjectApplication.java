package com.wtn.miniproject;

import jakarta.persistence.*;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.*;

@SpringBootApplication
public class MiniProjectApplication {
    public static void main(String[] args) { SpringApplication.run(MiniProjectApplication.class, args); }

    @Bean
    CommandLineRunner seed(StudentRepo studentRepo, CourseRepo courseRepo, MarkRepo markRepo, UserRepo userRepo, PasswordEncoder encoder) {
        return args -> {
            if (userRepo.count() == 0) {
                userRepo.saveAll(List.of(
                        new AppUser("raghavendra", encoder.encode("admin123"), "ADMIN", "raghavendra@example.edu"),
                        new AppUser("faculty", encoder.encode("faculty123"), "FACULTY", "faculty@example.edu"),
                        new AppUser("ram", encoder.encode("student123"), "STUDENT", "ram@example.edu")
                ));
            }
            if (studentRepo.count() == 0) {
                studentRepo.saveAll(List.of(
                        new StudentEntity("Raghavendra", "CSE", "raghavendra@example.edu", 92.0),
                        new StudentEntity("Ram", "CSE", "ram@example.edu", 88.0),
                        new StudentEntity("Sita", "ECE", "sita@example.edu", 95.0),
                        new StudentEntity("Laxman", "IT", "laxman@example.edu", 84.0),
                        new StudentEntity("Roy", "MECH", "roy@example.edu", 79.0),
                        new StudentEntity("Sunny", "ECE", "sunny@example.edu", 91.0)
                ));
            }
            if (courseRepo.count() == 0) {
                courseRepo.saveAll(List.of(
                        new CourseEntity("Spring Boot Microservices", 4, "CSE"),
                        new CourseEntity("React JS & TypeScript", 4, "IT"),
                        new CourseEntity("Database Systems (MySQL)", 3, "CSE"),
                        new CourseEntity("Cloud & Kafka Streaming", 3, "ECE")
                ));
            }
            if (markRepo.count() == 0) {
                markRepo.saveAll(List.of(
                        new MarkEntity(1L, "Raghavendra", "Spring Boot Microservices", 92.0, "A+"),
                        new MarkEntity(2L, "Ram", "Spring Boot Microservices", 88.0, "A"),
                        new MarkEntity(3L, "Sita", "Cloud & Kafka Streaming", 95.0, "A+"),
                        new MarkEntity(4L, "Laxman", "React JS & TypeScript", 84.0, "A"),
                        new MarkEntity(5L, "Roy", "Database Systems (MySQL)", 79.0, "B+"),
                        new MarkEntity(6L, "Sunny", "Cloud & Kafka Streaming", 91.0, "A+")
                ));
            }
        };
    }
}

@Entity @Table(name = "users")
class AppUser {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(unique = true) private String username;
    private String password;
    private String role;
    private String email;
    public AppUser() {}
    public AppUser(String username, String password, String role, String email) {
        this.username = username; this.password = password; this.role = role; this.email = email;
    }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
    public String getEmail() { return email; }
}

@Entity @Table(name = "students")
class StudentEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long studentId;
    private String studentName;
    private String department;
    private String email;
    private Double marks;
    public StudentEntity() {}
    public StudentEntity(String studentName, String department, String email, Double marks) {
        this.studentName = studentName; this.department = department; this.email = email; this.marks = marks;
    }
    public Long getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String n) { this.studentName = n; }
    public String getDepartment() { return department; }
    public void setDepartment(String d) { this.department = d; }
    public String getEmail() { return email; }
    public void setEmail(String e) { this.email = e; }
    public Double getMarks() { return marks; }
    public void setMarks(Double m) { this.marks = m; }
}

@Entity @Table(name = "courses")
class CourseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long courseId;
    private String courseName;
    private Integer credits;
    private String department;
    public CourseEntity() {}
    public CourseEntity(String courseName, Integer credits, String department) {
        this.courseName = courseName; this.credits = credits; this.department = department;
    }
    public Long getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    public Integer getCredits() { return credits; }
    public String getDepartment() { return department; }
}

@Entity @Table(name = "marks")
class MarkEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long markId;
    private Long studentId;
    private String studentName;
    private String courseName;
    private Double score;
    private String grade;
    public MarkEntity() {}
    public MarkEntity(Long studentId, String studentName, String courseName, Double score, String grade) {
        this.studentId = studentId; this.studentName = studentName; this.courseName = courseName; this.score = score; this.grade = grade;
    }
    public Long getMarkId() { return markId; }
    public Long getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getCourseName() { return courseName; }
    public Double getScore() { return score; }
    public void setScore(Double s) { this.score = s; }
    public String getGrade() { return grade; }
    public void setGrade(String g) { this.grade = g; }
}

interface UserRepo extends JpaRepository<AppUser, Long> { Optional<AppUser> findByUsername(String username); }
interface StudentRepo extends JpaRepository<StudentEntity, Long> {}
interface CourseRepo extends JpaRepository<CourseEntity, Long> {}
interface MarkRepo extends JpaRepository<MarkEntity, Long> {}

// RFC 7519 HS256 JWT Utility (zero external dependency)
@Component
class JwtService {
    private final byte[] secret;
    private final Base64.Encoder b64e = Base64.getUrlEncoder().withoutPadding();
    private final Base64.Decoder b64d = Base64.getUrlDecoder();

    JwtService(@Value("${app.jwt.secret}") String secretStr) {
        this.secret = secretStr.getBytes(StandardCharsets.UTF_8);
    }

    public String generateToken(String username, String role) {
        String header = b64e.encodeToString("{\"alg\":\"HS256\",\"typ\":\"JWT\"}".getBytes(StandardCharsets.UTF_8));
        long exp = Instant.now().plusSeconds(3600).getEpochSecond();
        String payloadJson = String.format("{\"sub\":\"%s\",\"role\":\"%s\",\"exp\":%d}", username, role, exp);
        String payload = b64e.encodeToString(payloadJson.getBytes(StandardCharsets.UTF_8));
        String sig = sign(header + "." + payload);
        return header + "." + payload + "." + sig;
    }

    public Map<String, String> verify(String token) {
        try {
            String[] parts = token.split("\\.");
            if (parts.length != 3) return null;
            if (!sign(parts[0] + "." + parts[1]).equals(parts[2])) return null;
            String payload = new String(b64d.decode(parts[1]), StandardCharsets.UTF_8);
            String sub = extract(payload, "sub");
            String role = extract(payload, "role");
            long exp = Long.parseLong(extractNum(payload, "exp"));
            if (Instant.now().getEpochSecond() > exp || sub == null || role == null) return null;
            return Map.of("sub", sub, "role", role);
        } catch (Exception e) { return null; }
    }

    private String sign(String data) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret, "HmacSHA256"));
            return b64e.encodeToString(mac.doFinal(data.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) { throw new RuntimeException(e); }
    }

    private String extract(String json, String key) {
        int i = json.indexOf("\"" + key + "\":\"");
        if (i < 0) return null;
        int start = i + key.length() + 4;
        return json.substring(start, json.indexOf("\"", start));
    }

    private String extractNum(String json, String key) {
        int i = json.indexOf("\"" + key + "\":");
        int start = i + key.length() + 3;
        int end = start;
        while (end < json.length() && Character.isDigit(json.charAt(end))) end++;
        return json.substring(start, end);
    }
}

@Component
class JwtAuthFilter extends OncePerRequestFilter {
    private final JwtService jwt;
    JwtAuthFilter(JwtService jwt) { this.jwt = jwt; }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {
        String auth = req.getHeader("Authorization");
        if (auth != null && auth.startsWith("Bearer ")) {
            Map<String, String> claims = jwt.verify(auth.substring(7));
            if (claims != null) {
                var authorities = List.of(new SimpleGrantedAuthority("ROLE_" + claims.get("role")));
                var authentication = new UsernamePasswordAuthenticationToken(claims.get("sub"), null, authorities);
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }
        chain.doFilter(req, res);
    }
}

@Configuration
@EnableMethodSecurity
class SecurityConfig {
    @Bean PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http, JwtAuthFilter jwtFilter) throws Exception {
        http.csrf(c -> c.disable())
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .exceptionHandling(e -> e
                .authenticationEntryPoint((req, res, ex) -> {
                    res.setStatus(401); res.setContentType("application/json");
                    res.getWriter().write("{\"status\":401,\"error\":\"Unauthorized\",\"message\":\"Valid JWT Bearer token required\"}");
                })
                .accessDeniedHandler((req, res, ex) -> {
                    res.setStatus(403); res.setContentType("application/json");
                    res.getWriter().write("{\"status\":403,\"error\":\"Forbidden\",\"message\":\"Insufficient role permissions for this endpoint\"}");
                }))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/students/**", "/api/courses/**", "/api/marks/**", "/api/notifications").hasAnyRole("ADMIN", "FACULTY", "STUDENT")
                .requestMatchers(HttpMethod.POST, "/api/students/**", "/api/courses/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/students/**", "/api/courses/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/marks/**").hasAnyRole("ADMIN", "FACULTY")
                .anyRequest().authenticated())
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}

@RestController @RequestMapping("/api")
class MiniProjectApiController {
    private final UserRepo userRepo;
    private final StudentRepo studentRepo;
    private final CourseRepo courseRepo;
    private final MarkRepo markRepo;
    private final PasswordEncoder encoder;
    private final JwtService jwt;
    private final List<String> notifications = new ArrayList<>(List.of(
            "[KAFKA student-events] Student Raghavendra registered & marks initialized",
            "[KAFKA student-events] Student Sita achieved 95 (A+) in Cloud & Kafka Streaming"
    ));

    MiniProjectApiController(UserRepo u, StudentRepo s, CourseRepo c, MarkRepo m, PasswordEncoder e, JwtService j) {
        this.userRepo = u; this.studentRepo = s; this.courseRepo = c; this.markRepo = m; this.encoder = e; this.jwt = j;
    }

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        AppUser user = userRepo.findByUsername(body.get("username")).orElse(null);
        if (user == null || !encoder.matches(body.get("password"), user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid username or password"));
        }
        String token = jwt.generateToken(user.getUsername(), user.getRole());
        return ResponseEntity.ok(Map.of("token", token, "username", user.getUsername(), "role", user.getRole(), "email", user.getEmail()));
    }

    @GetMapping("/students") public List<StudentEntity> students() { return studentRepo.findAll(); }

    @PostMapping("/students")
    public ResponseEntity<StudentEntity> addStudent(@RequestBody StudentEntity s) {
        StudentEntity saved = studentRepo.save(s);
        notifications.add(0, "[KAFKA student-events] Student " + saved.getStudentName() + " registered via ADMIN");
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/students/{id}")
    public Map<String, Object> deleteStudent(@PathVariable Long id) {
        studentRepo.deleteById(id);
        return Map.of("message", "Deleted student " + id);
    }

    @GetMapping("/courses") public List<CourseEntity> courses() { return courseRepo.findAll(); }
    @PostMapping("/courses") public ResponseEntity<CourseEntity> addCourse(@RequestBody CourseEntity c) { return ResponseEntity.status(HttpStatus.CREATED).body(courseRepo.save(c)); }

    @GetMapping("/marks") public List<MarkEntity> marks() { return markRepo.findAll(); }

    @PutMapping("/marks/{id}")
    public MarkEntity updateMark(@PathVariable Long id, @RequestBody Map<String, Double> payload) {
        MarkEntity m = markRepo.findById(id).orElseThrow();
        double score = payload.get("score");
        m.setScore(score);
        m.setGrade(score >= 90 ? "A+" : score >= 80 ? "A" : score >= 70 ? "B+" : "B");
        return markRepo.save(m);
    }

    @GetMapping("/notifications") public List<String> getNotifications() { return notifications; }
}
