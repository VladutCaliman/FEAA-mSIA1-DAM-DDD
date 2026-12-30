CREATE UNIQUE INDEX UX_Follows_From_To
    ON dbo.Follows ($from_id, $to_id);
GO