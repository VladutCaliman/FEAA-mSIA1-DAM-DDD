CREATE PROCEDURE sp_following
(
    @a_username VARCHAR(50)
)
AS
BEGIN
    SELECT
        account.username,
        profile.name,
        profile.bio
    FROM account
    INNER JOIN profile ON account.id = profile.account_id
    WHERE account.username IN (
        SELECT
            b.username
        FROM account a, follows, account b
        WHERE MATCH (a-(follows)->b)
        AND (a.username = @a_username AND a.status = 'Active')
    );
END
GO

GRANT EXECUTE ON OBJECT::dbo.sp_following TO ${DB_USERNAME};
GO