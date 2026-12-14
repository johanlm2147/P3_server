        package com.cassconnect.server.entity;

        import jakarta.persistence.*;

        @Entity
        @Table(name = "\"groups\"")//quoted because GROUPS is a reserved word in MySQL
        public class Groups {
            //marks id attribute as primary key
            @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)//auto increment the id
            @Column(name = "group_id")
            private Long groupId;

            //foreign key to the information table
            @ManyToOne(optional = false)
            @JoinColumn(name = "information_id")
            private Information information;

            private boolean verification;


            //Setters and Getters

            public Long getGroupId() {
                return groupId;
            }

            public void setGroupId(Long groupId) {
                this.groupId = groupId;
            }

            public Information getInformation() {
                return information;
            }

            public void setInformation(Information information) {
                this.information = information;
            }

            public boolean isVerification() {
                return verification;
            }

            public void setVerification(boolean verification) {
                this.verification = verification;
            }
        }