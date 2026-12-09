CREATE PROCEDURE sp_follow
(
    @a_username VARCHAR(25),
    @a_toFollow VARCHAR(25)
)
AS
BEGIN
    INSERT INTO follows VALUES (
       (SELECT $node_id FROM account WHERE username = @a_username AND status = 'ACTIVE'),
       (SELECT $node_id FROM account WHERE username = @a_toFollow AND status = 'ACTIVE')
   );
END
GO

GRANT EXECUTE ON OBJECT::dbo.sp_follow TO ${DB_USERNAME};
GO