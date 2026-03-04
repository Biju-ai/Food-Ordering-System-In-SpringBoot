--liquibase formatted sql
--changeset biju:1

INSERT into user_detail(first_name,
                        last_name,
                        email,
                        phone_number,
                        password,
                        date_of_birth,
                        gender,
                        is_admin)
VALUES ("biju",
        "shrestha",
        "biju@gmail.com",
        "123456",
        "$12$X67.kV4wnhhpcM7FrgLtyOF9r6qDC629sul6Kbo2r7oDL1Cqxy60G",
        "2060-03-02",
        "male",
        true)