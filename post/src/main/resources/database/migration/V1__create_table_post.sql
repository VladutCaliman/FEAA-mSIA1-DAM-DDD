CREATE TABLE dbo.post (
    id       UNIQUEIDENTIFIER NOT NULL,
    username VARCHAR(255)     NOT NULL,
    content  VARCHAR(255)     NOT NULL,
    status   VARCHAR(255)     NOT NULL,

    CONSTRAINT PK_post
        PRIMARY KEY (id)
);
GO