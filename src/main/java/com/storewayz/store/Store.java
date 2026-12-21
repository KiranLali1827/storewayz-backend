package com.storewayz.store;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Generated;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity                       // "This class is a table row"
@Table(name = "stores")       // ...of the table "stores"
public class Store {

    @Id                                         // primary key
    @GeneratedValue(strategy = GenerationType.UUID)  // Java creates the UUID
    private UUID id;

    @Generated                                  // the DATABASE fills this (SWZ-1001)...
    @Column(insertable = false, updatable = false)   // ...so Java never writes it
    private String code;

    @Column(nullable = false, length = 80)
    private String name;

    @Column(name = "owner_name", nullable = false, length = 100)  // Java camelCase ↔ SQL snake_case
    private String ownerName;

    @Column(nullable = false, length = 150)
    private String email;

    @Column(nullable = false, unique = true, length = 10)
    private String phone;

    @Column(name = "gst_number", unique = true, length = 15)
    private String gstNumber;

    @Column(nullable = false, length = 20)
    private String status = "pending";          // every new store starts pending

    @Column(name = "status_reason", columnDefinition = "text")
    private String statusReason;

    @CreationTimestamp                          // Hibernate sets it on insert
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp                            // Hibernate updates it on every save
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected Store() { }                       // JPA needs an empty constructor

    public Store(String name, String ownerName, String email, String phone) {
        this.name = name;
        this.ownerName = ownerName;
        this.email = email;
        this.phone = phone;
    }

    // --- getters (read-only from outside) ---
    public UUID getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getOwnerName() { return ownerName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getGstNumber() { return gstNumber; }
    public String getStatus() { return status; }
    public String getStatusReason() { return statusReason; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}