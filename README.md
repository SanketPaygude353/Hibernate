# 📝 Hibernate & JPA Annotations — Complete Cheat Sheet (With Examples)

A clean, developer-friendly guide for interviews and real projects.

## ✅ 1. Entity Mapping Annotations
@Entity

Marks a class as a JPA entity.

@Entity
public class Student {}

@Table(name = "students")

Maps the entity to a table.

@Entity
@Table(name = "students")
public class Student {}

@Id

Primary key field.

@Id
private int id;

@GeneratedValue(strategy = GenerationType.IDENTITY)
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;

@Column(name = "student_name", nullable = false)
@Column(name = "student_name", nullable = false)
private String name;

@Transient

Not saved in DB.

@Transient
private int tempValue;

@Lob

Stores large content (CLOB/BLOB).

@Lob
private String description;

## ✅ 2. Relationship Annotations
### 🔹 One-to-One
@OneToOne
@JoinColumn(name = "profile_id")
private Profile profile;

### 🔹 One-to-Many
@OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
private List<Marks> marks;

### 🔹 Many-to-One
@ManyToOne
@JoinColumn(name = "dept_id")
private Department department;

### 🔹 Many-to-Many
@ManyToMany
@JoinTable(
    name = "student_course",
    joinColumns = @JoinColumn(name = "student_id"),
    inverseJoinColumns = @JoinColumn(name = "course_id")
)
private List<Course> courses;

✅ Common Options
Option	Description
cascade = CascadeType.ALL	Propagate operations
fetch = FetchType.LAZY	Load only when needed
fetch = FetchType.EAGER	Load immediately
orphanRemoval = true	Remove unlinked children
## ✅ 3. Inheritance Annotations
@Inheritance(strategy = InheritanceType.JOINED)
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Employee {}

@DiscriminatorColumn(name = "role")
@DiscriminatorColumn(name = "role")

@DiscriminatorValue("ADMIN")
@DiscriminatorValue("ADMIN")
public class Admin extends Employee {}

@MappedSuperclass
@MappedSuperclass
public class BaseEntity {
    @Id
    @GeneratedValue
    private int id;
}

## ✅ 4. Advanced Column-Level Annotations
@Enumerated(EnumType.STRING)
@Enumerated(EnumType.STRING)
private Status status;

@Temporal(TemporalType.DATE)
@Temporal(TemporalType.DATE)
private Date dob;

@Embedded & @Embeddable
@Embeddable
public class Address {
    private String city;
}

@Entity
public class Employee {
    @Embedded
    private Address address;
}

## ✅ 5. Validation (Hibernate Validator)
Annotation	Purpose
@NotNull	Must not be null
@Size(min, max)	String length
@Min / @Max	Number validation
@Email	Email format
@Pattern(regex)	Custom pattern
## ✅ 6. Hibernate-Specific Annotations
@CreationTimestamp
@CreationTimestamp
private LocalDateTime createdAt;

@UpdateTimestamp
@UpdateTimestamp
private LocalDateTime updatedAt;

@Formula("salary * 12")

Virtual column.

@Formula("salary * 12")
private int yearlySalary;

@NaturalId
@NaturalId
private String email;

## ✅ 7. Transaction & Persistence
@Transactional
@Transactional
public void saveStudent() {}

@PersistenceContext
@PersistenceContext
private EntityManager em;
