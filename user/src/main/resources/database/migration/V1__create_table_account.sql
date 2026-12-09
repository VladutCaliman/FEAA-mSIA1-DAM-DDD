CREATE TABLE dbo.account (
     id       UNIQUEIDENTIFIER NOT NULL,
     email    VARCHAR(255)     NOT NULL,
     password VARCHAR(255)     NOT NULL,
     role     VARCHAR(255)     NOT NULL,
     status   VARCHAR(255)     NOT NULL,
     username VARCHAR(255)     NOT NULL,

     CONSTRAINT PK_account
        PRIMARY KEY CLUSTERED (id),

     CONSTRAINT UQ_account_username
         UNIQUE (username),

     CONSTRAINT UQ_account_email
         UNIQUE (email),

     CONSTRAINT CK_account_role
         CHECK (role IN ('MODERATOR', 'STANDARD')),

     CONSTRAINT CK_account_status
         CHECK (status IN ('INACTIVE', 'ACTIVE'))
) AS NODE;
GO