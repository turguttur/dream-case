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
    (2, 'user2', 2, 500, 'US'),
    (3, 'user3', 3, 2000, 'UK'),
    (4, 'user4', 4, 1000, 'FR'),
    (5, 'user5', 5, 500, 'DE'),
    (6, 'user6', 6, 2000, 'TR'),
    (7, 'user7', 7, 1000, 'US'),
    (8, 'user8', 8, 500, 'UK'),
    (9, 'user9', 9, 2000, 'FR'),
    (10, 'user10', 20, 1000, 'DE'),
    (11, 'user11', 25, 2000, 'TR'),
    (12, 'user12', 30, 1000, 'US'),
    (13, 'user13', 35, 500, 'UK'),
    (14, 'user14', 40, 2000, 'FR'),
    (15, 'user15', 45, 1000, 'DE'),
    (16, 'user16', 20, 1000, 'DE'),
    (17, 'user17', 25, 2000, 'TR'),
    (18, 'user18', 30, 1000, 'US'),
    (19, 'user19', 35, 500, 'UK'),
    (20, 'user20', 40, 2000, 'FR');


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
    (1, 'Tournament A', CONVERT_TZ(DATE_ADD(CONCAT(CURDATE(), ' 00:00:00'), INTERVAL -1 DAY), '+00:00', 'UTC'), CONVERT_TZ(DATE_ADD(CONCAT(CURDATE(), ' 20:00:00'), INTERVAL -1 DAY), '+00:00', 'UTC')),
    (2, 'Tournament B', CONVERT_TZ(DATE_ADD(CONCAT(CURDATE(), ' 00:00:00'), INTERVAL -2 DAY), '+00:00', 'UTC'), CONVERT_TZ(DATE_ADD(CONCAT(CURDATE(), ' 20:00:00'), INTERVAL -2 DAY), '+00:00', 'UTC')),
    (3, 'Tournament C', CONVERT_TZ(DATE_ADD(CONCAT(CURDATE(), ' 00:00:00'), INTERVAL -3 DAY), '+00:00', 'UTC'), CONVERT_TZ(DATE_ADD(CONCAT(CURDATE(), ' 20:00:00'), INTERVAL -3 DAY), '+00:00', 'UTC')),
    (4, 'Tournament D', CONVERT_TZ(DATE_ADD(CONCAT(CURDATE(), ' 00:00:00'), INTERVAL -4 DAY), '+00:00', 'UTC'), CONVERT_TZ(DATE_ADD(CONCAT(CURDATE(), ' 20:00:00'), INTERVAL -4 DAY), '+00:00', 'UTC')),
    (5, 'Tournament E', CONVERT_TZ(DATE_ADD(CONCAT(CURDATE(), ' 00:00:00'), INTERVAL -5 DAY), '+00:00', 'UTC'), CONVERT_TZ(DATE_ADD(CONCAT(CURDATE(), ' 20:00:00'), INTERVAL -5 DAY), '+00:00', 'UTC'));

-- Dumping structure for table `groups`
CREATE TABLE `tournament_groups` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `tournament_id` bigint(20) NOT NULL,
  PRIMARY KEY (`id`),
  CONSTRAINT `fk_tournament_id` FOREIGN KEY (`tournament_id`) REFERENCES `tournaments` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Dumping data for table `groups`
INSERT INTO `tournament_groups` (`id`, `name`, `tournament_id`)
VALUES
    (1, 'Group 1 for Tournament A', 1),
    (2, 'Group 2 for Tournament A', 1),
    (3, 'Group 1 for Tournament B', 2),
    (4, 'Group 2 for Tournament B', 2),
    (5, 'Group 1 for Tournament C', 3),
    (6, 'Group 2 for Tournament C', 3),
    (7, 'Group 1 for Tournament D', 4),
    (8, 'Group 2 for Tournament D', 4),
    (9, 'Group 3 for Tournament D', 4),
    (10, 'Group 1 for Tournament E', 5),
    (11, 'Group 2 for Tournament E', 5),
    (12, 'Group 3 for Tournament E', 5);

-- Dumping structure for table `user_group`
CREATE TABLE `user_group` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NOT NULL,
  `group_id` bigint(20) NOT NULL,
  `score` int DEFAULT 0,
  PRIMARY KEY (`id`),
  CONSTRAINT `fk_user_id` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE,
  CONSTRAINT `fk_group_id` FOREIGN KEY (`group_id`) REFERENCES `tournament_groups` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Dumping data for table `user_group`
INSERT INTO `user_group` (`id`, `user_id`, `group_id`)
VALUES
    (1, 1, 1),
    (2, 1, 2),
    (3, 2, 3),
    (4, 3, 1),
    (5, 3, 3);