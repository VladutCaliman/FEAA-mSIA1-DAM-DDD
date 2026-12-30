CREATE PROCEDURE sp_follow
(
    @a_username VARCHAR(255),
    @a_toFollow VARCHAR(255)
)
AS
BEGIN
    INSERT INTO follows VALUES (
       (SELECT $node_id FROM account WHERE username = @a_username AND status = 'ACTIVE'),
       (SELECT $node_id FROM account WHERE username = @a_toFollow AND status = 'ACTIVE')
   );
END
GO