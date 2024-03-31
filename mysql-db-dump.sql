-- Dumping structure for table `users`
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(255) NOT NULL,
  `level` int NOT NULL,
  `coins` int NOT NULL,
  `country` varchar(255) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Dumping data for table `users`
INSERT INTO `users` (`id`, `username`, `level`, `coins`, `country`)
VALUES
    (1, 'user1', 1, 1000, 'TR'),
    (2, 'user2', 1, 500, 'US'),
    (3, 'user3', 1, 2000, 'UK'),
    (4, 'user1', 1, 1000, 'FR'),
    (5, 'user2', 1, 500, 'DE'),
    (6, 'user3', 1, 2000, 'TR'),
    (7, 'user1', 1, 1000, 'US'),
    (8, 'user2', 1, 500, 'UK'),
    (9, 'user3', 1, 2000, 'FR'),
    (10, 'user1', 1, 1000, 'DE'),
    (11, 'user2', 1, 500, 'TR'),
    (12, 'user3', 1, 2000, 'DE');


-- Dumping structure for table `tournaments`
CREATE TABLE `tournaments` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `start_date` datetime DEFAULT NULL,
  `end_date` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Dumping data for table `tournaments`
INSERT INTO `tournaments` (`id`, `name`, `start_date`, `end_date`)
VALUES
    (1, 'Tournament A', CONVERT_TZ(CONCAT(CURDATE(), ' 00:00:00'), '+00:00', 'UTC'), CONVERT_TZ(CONCAT(CURDATE(), ' 20:00:00'), '+00:00', 'UTC')),
    (2, 'Tournament B', CONVERT_TZ(CONCAT(CURDATE(), ' 00:00:00'), '+00:00', 'UTC'), CONVERT_TZ(CONCAT(CURDATE(), ' 20:00:00'), '+00:00', 'UTC')),
    (3, 'Tournament C', CONVERT_TZ(CONCAT(CURDATE(), ' 00:00:00'), '+00:00', 'UTC'), CONVERT_TZ(CONCAT(CURDATE(), ' 20:00:00'), '+00:00', 'UTC'));

-- Dumping structure for table `groups`
CREATE TABLE `groups` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `tournament_id` bigint(20) NOT NULL,
  `start_date` date DEFAULT NULL,
  `end_date` date DEFAULT NULL,
  PRIMARY KEY (`id`),
  CONSTRAINT `fk_tournament_id` FOREIGN KEY (`tournament_id`) REFERENCES `tournaments` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Dumping data for table `groups`
INSERT INTO `groups` (`id`, `name`, `tournament_id`, `start_date`, `end_date`)
VALUES
    (1, 'Group 1 for Tournament A', 1, '2024-01-01', '2024-01-05'),
    (2, 'Group 2 for Tournament A', 1, '2024-01-06', '2024-01-10'),
    (3, 'Group 1 for Tournament B', 2, '2024-02-01', '2024-02-05'),
    (4, 'Group 2 for Tournament B', 2, '2024-02-06', '2024-02-10'),
    (5, 'Group 1 for Tournament C', 3, '2024-03-01', '2024-03-05'),
    (6, 'Group 2 for Tournament C', 3, '2024-03-06', '2024-03-10');

-- Dumping structure for table `user_group`
CREATE TABLE `user_group` (
  `user_id` bigint(20) NOT NULL,
  `group_id` bigint(20) NOT NULL,
  PRIMARY KEY (`user_id`, `group_id`),
  CONSTRAINT `fk_user_id` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE,
  CONSTRAINT `fk_group_id` FOREIGN KEY (`group_id`) REFERENCES `groups` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Dumping data for table `user_group`
INSERT INTO `user_group` (`user_id`, `group_id`)
VALUES
    (1, 1),
    (1, 2),
    (2, 3),
    (3, 1),
    (3, 3);