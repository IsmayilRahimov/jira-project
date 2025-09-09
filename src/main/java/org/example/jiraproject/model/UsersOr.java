package org.example.jiraproject.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
// entity DB-ya bir cedvel kimi tanitdirmaq ucun istifade olunur yeni DB-ya deyirikki bu classi DB-da cedvel kimi yarat:
@Data   // getter setter istifade etmek ucun hemcinin private fildler ucun:
@AllArgsConstructor  //butun fildleri istifade etmek ucun constructor yaradiriq:
@NoArgsConstructor   // bos constructor yaradiriq
@Table(name = "users")   // table yeni "Cedvel" adi = users olacaq
public class UsersOr {

    @Id // primary keydir. Yeni biz herdefe ID artanda ozu avtomatik ID-ni artiracaq:
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // biz bunu yazmasaq ID-ni herdefe ozumuz artirmali olacayiq:
    private Long id;          // istifadeci ID-si

    // @Column fildi bu sutunun cedvelde nece saxlanilacagini gosterir:
    @Column(nullable = false, unique = true, length = 100)
    //nullable =false bu sutun yeni bos qala bilmez: unique = true : yeni  2 eyni adda username ola bilmez : yalniz bir dene ola biler : Uzunluq ise max 100 ola biler
    private String username;  // istifadeci adi

    @Column(nullable = false, length = 100) // sifre bos ola bilmez:  max uzunluq varchar 100 ola biler:
    private String password;  // istifadeci parolu

    @Column(nullable = false, length = 60)
    private String role;    // istifadeci rolu
}
