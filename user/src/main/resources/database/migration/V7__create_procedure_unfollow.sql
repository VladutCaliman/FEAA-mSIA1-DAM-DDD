CREATE PROCEDURE sp_unfollow
(
    @a_username VARCHAR(255),
    @a_toUnfollow VARCHAR(255)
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