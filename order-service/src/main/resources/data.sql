INSERT INTO Orders (order_status, price) VALUES
                                             ('CONFIRMED', 3098.00),
                                             ('PENDING', 1799.00),
                                             ('CANCELLED', 14999.00),
                                             ('CONFIRMED', 7498.00),
                                             ('PENDING', 999.00);

INSERT INTO order_item (product_id, quantity, order_id) VALUES
                                                            (1, 2, 1),
                                                            (3, 1, 1),
                                                            (6, 1, 2),
                                                            (4, 1, 3),
                                                            (7, 1, 4),
                                                            (9, 1, 4),
                                                            (5, 1, 5);