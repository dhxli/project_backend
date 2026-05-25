-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Хост: 127.0.0.1
-- Время создания: Май 25 2026 г., 18:21
-- Версия сервера: 10.4.32-MariaDB
-- Версия PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- База данных: `course_work`
--

-- --------------------------------------------------------

--
-- Структура таблицы `bookings`
--

CREATE TABLE `bookings` (
  `id` bigint(20) NOT NULL,
  `ride_id` bigint(20) NOT NULL,
  `passenger_id` bigint(20) NOT NULL,
  `seats_booked` int(11) NOT NULL,
  `status` varchar(255) DEFAULT NULL,
  `created_at` datetime DEFAULT current_timestamp(),
  `updated_at` datetime DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Структура таблицы `reviews`
--

CREATE TABLE `reviews` (
  `id` bigint(20) NOT NULL,
  `reviewer_id` bigint(20) NOT NULL,
  `reviewed_id` bigint(20) NOT NULL,
  `ride_id` bigint(20) NOT NULL,
  `rating` int(11) NOT NULL,
  `comment` varchar(500) DEFAULT NULL,
  `created_at` datetime DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Структура таблицы `rides`
--

CREATE TABLE `rides` (
  `id` bigint(20) NOT NULL,
  `driver_id` bigint(20) NOT NULL,
  `origin_address` varchar(255) NOT NULL,
  `origin_lat` double NOT NULL,
  `origin_lng` double NOT NULL,
  `destination_address` varchar(255) NOT NULL,
  `destination_lat` double NOT NULL,
  `destination_lng` double NOT NULL,
  `departure_time` datetime NOT NULL,
  `total_seats` int(11) NOT NULL,
  `available_seats` int(11) NOT NULL,
  `price_per_seat` decimal(38,2) NOT NULL,
  `status` varchar(255) DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  `trunk_space` varchar(255) NOT NULL,
  `ride_type` varchar(255) NOT NULL,
  `car_model` varchar(255) DEFAULT NULL,
  `car_color` varchar(255) DEFAULT NULL,
  `created_at` datetime DEFAULT current_timestamp(),
  `car_type` varchar(255) DEFAULT NULL,
  `requires_free_trunk` bit(1) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Дамп данных таблицы `rides`
--

INSERT INTO `rides` (`id`, `driver_id`, `origin_address`, `origin_lat`, `origin_lng`, `destination_address`, `destination_lat`, `destination_lng`, `departure_time`, `total_seats`, `available_seats`, `price_per_seat`, `status`, `description`, `trunk_space`, `ride_type`, `car_model`, `car_color`, `created_at`, `car_type`, `requires_free_trunk`) VALUES
(16, 8, '52.2852, 104.2803', 52.28515780328891, 104.28034332275386, '52.2729, 104.2903', 52.27294414285671, 104.29029968261717, '2026-05-25 15:40:00', 3, 3, 200.00, 'COMPLETED', '123\nwe', 'free', 'city', NULL, NULL, '2026-05-25 23:39:52', NULL, NULL),
(17, 8, '52.2687, 104.3136', 52.2687317513752, 104.31364562988281, '52.3125, 104.2501', 52.312520961297636, 104.25013092041011, '2026-05-25 15:41:00', 2, 2, 0.00, 'COMPLETED', '', 'free', 'intercity', NULL, NULL, '2026-05-25 23:40:20', NULL, NULL),
(18, 8, '52.2976, 104.2965', 52.29757857326213, 104.2964794921875, '52.2763, 104.3415', 52.27631376639592, 104.3414547729492, '2026-05-25 15:46:00', 2, 2, 0.00, 'COMPLETED', '', 'free', 'city', NULL, NULL, '2026-05-25 23:45:43', NULL, NULL);

-- --------------------------------------------------------

--
-- Структура таблицы `users`
--

CREATE TABLE `users` (
  `id` bigint(20) NOT NULL,
  `full_name` varchar(255) NOT NULL,
  `email` varchar(100) DEFAULT NULL,
  `password_hash` varchar(255) NOT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `avatar_url` varchar(500) DEFAULT NULL,
  `rating` double DEFAULT 0,
  `review_count` int(11) DEFAULT 0,
  `bio` varchar(255) DEFAULT NULL,
  `role` varchar(255) DEFAULT NULL,
  `car_brand` varchar(255) DEFAULT NULL,
  `car_number` varchar(255) DEFAULT NULL,
  `car_color` varchar(255) DEFAULT NULL,
  `created_at` datetime DEFAULT current_timestamp(),
  `has_free_trunk` bit(1) DEFAULT NULL,
  `car_model` varchar(255) DEFAULT NULL,
  `fuel_consumption` decimal(38,2) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Дамп данных таблицы `users`
--

INSERT INTO `users` (`id`, `full_name`, `email`, `password_hash`, `phone`, `avatar_url`, `rating`, `review_count`, `bio`, `role`, `car_brand`, `car_number`, `car_color`, `created_at`, `has_free_trunk`, `car_model`, `fuel_consumption`) VALUES
(8, 'Иванов Иван Иванович', NULL, '$2a$10$ntkHhLqfrEZx6/6dkXodAOkAlyQAvHgScU/RRgIJJakcXu9EUaGde', '89991231122', NULL, 0, 0, '', 'USER', 'qwe', 'qwe', 'qwe', '2026-05-25 23:35:31', NULL, 'qwe', 10.00),
(9, 'Петров Петр Петрович', 'petr@petr.petr', '$2a$10$aOnOMEaEC0bIkDAAisWhxOMd2QrADP1oJTpp0y/WgPP6ZPulNqKU6', '89991231111', NULL, 0, 0, NULL, 'USER', NULL, NULL, NULL, '2026-05-25 23:41:20', NULL, NULL, NULL);

--
-- Индексы сохранённых таблиц
--

--
-- Индексы таблицы `bookings`
--
ALTER TABLE `bookings`
  ADD PRIMARY KEY (`id`),
  ADD KEY `ride_id` (`ride_id`),
  ADD KEY `passenger_id` (`passenger_id`);

--
-- Индексы таблицы `reviews`
--
ALTER TABLE `reviews`
  ADD PRIMARY KEY (`id`),
  ADD KEY `reviewer_id` (`reviewer_id`),
  ADD KEY `reviewed_id` (`reviewed_id`),
  ADD KEY `ride_id` (`ride_id`);

--
-- Индексы таблицы `rides`
--
ALTER TABLE `rides`
  ADD PRIMARY KEY (`id`),
  ADD KEY `driver_id` (`driver_id`);

--
-- Индексы таблицы `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `full_name` (`full_name`);

--
-- AUTO_INCREMENT для сохранённых таблиц
--

--
-- AUTO_INCREMENT для таблицы `bookings`
--
ALTER TABLE `bookings`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT для таблицы `reviews`
--
ALTER TABLE `reviews`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT для таблицы `rides`
--
ALTER TABLE `rides`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=19;

--
-- AUTO_INCREMENT для таблицы `users`
--
ALTER TABLE `users`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- Ограничения внешнего ключа сохраненных таблиц
--

--
-- Ограничения внешнего ключа таблицы `bookings`
--
ALTER TABLE `bookings`
  ADD CONSTRAINT `bookings_ibfk_1` FOREIGN KEY (`ride_id`) REFERENCES `rides` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `bookings_ibfk_2` FOREIGN KEY (`passenger_id`) REFERENCES `users` (`id`) ON DELETE CASCADE;

--
-- Ограничения внешнего ключа таблицы `reviews`
--
ALTER TABLE `reviews`
  ADD CONSTRAINT `reviews_ibfk_1` FOREIGN KEY (`reviewer_id`) REFERENCES `users` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `reviews_ibfk_2` FOREIGN KEY (`reviewed_id`) REFERENCES `users` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `reviews_ibfk_3` FOREIGN KEY (`ride_id`) REFERENCES `rides` (`id`) ON DELETE CASCADE;

--
-- Ограничения внешнего ключа таблицы `rides`
--
ALTER TABLE `rides`
  ADD CONSTRAINT `rides_ibfk_1` FOREIGN KEY (`driver_id`) REFERENCES `users` (`id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
