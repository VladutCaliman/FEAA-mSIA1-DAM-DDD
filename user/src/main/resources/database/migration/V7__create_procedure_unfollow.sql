CREATE PROCEDURE sp_unfollow
(
    @a_username VARCHAR(25),
    @a_toUnfollow VARCHAR(25)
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

GRANT EXECUTE ON OBJECT::dbo.sp_unfollow TO ${DB_USERNAME};
GO