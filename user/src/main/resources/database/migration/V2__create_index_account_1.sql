CREATE NONCLUSTERED INDEX IX_account_username_status
    ON dbo.account (username, status);
GO