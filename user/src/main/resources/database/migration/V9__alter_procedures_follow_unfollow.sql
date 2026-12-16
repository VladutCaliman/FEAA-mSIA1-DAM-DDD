ALTER PROCEDURE sp_follow
(
    @a_username VARCHAR(50),
    @a_toFollow VARCHAR(50)
)
AS
BEGIN
    INSERT INTO follows VALUES (
           (SELECT $node_id FROM account WHERE username = @a_username AND status = 'ACTIVE'),
           (SELECT $node_id FROM account WHERE username = @a_toFollow AND status = 'ACTIVE')
       );
END
GO

ALTER PROCEDURE sp_unfollow
(
    @a_username VARCHAR(50),
    @a_toUnfollow VARCHAR(50)
)
AS
BEGIN
    DELETE FROM follows
    WHERE $from_id = (
        SELECT $node_id
        FROM account
        WHERE username = @a_username AND status = 'ACTIVE'
    )
    AND $to_id = (
        SELECT $node_id
        FROM account
        WHERE username = @a_toUnfollow AND status = 'ACTIVE'
    );
END
GO