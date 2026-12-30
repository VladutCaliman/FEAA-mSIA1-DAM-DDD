CREATE TABLE dbo.profile (
     account_id UNIQUEIDENTIFIER NOT NULL,
     bio        VARCHAR(255)     NOT NULL,
     name       VARCHAR(255)     NOT NULL,

     CONSTRAINT PK_profile
         PRIMARY KEY CLUSTERED (account_id)
);
GO