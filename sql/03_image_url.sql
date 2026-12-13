-- =====================================================
-- DML : 선수 프로필 이미지 URL 저장 (삼성 라이온즈 공식 홈페이지 선수단 이미지)
-- 크리스 페덱은 현재 공식 선수단 명단에서 빠져 이미지가 없으므로 NULL 유지
-- (프론트엔드에서 기본 이미지로 대체 출력)
-- =====================================================
UPDATE public.cheer_songs AS c
SET image_url = v.image_url
FROM (VALUES
  ('김영웅',      'https://www.samsunglions.com/upload/player/A0468_player_img_square(2).png'),
  ('이재현',      'https://www.samsunglions.com/upload/player/A0466_player_img_square(2).png'),
  ('김지찬',      'https://www.samsunglions.com/upload/player/A0428_player_img_square(2).png'),
  ('르윈 디아즈', 'https://www.samsunglions.com/upload/player/A0549_player_img_square(2).png'),
  ('강민호',      'https://www.samsunglions.com/upload/player/A0354_player_img_square(2).png'),
  ('최형우',      'https://www.samsunglions.com/upload/player/A0616_player_img_square(4).jpg'),
  ('김성윤',      'https://www.samsunglions.com/upload/player/A0326_player_img_square(2).png'),
  ('박승규',      'https://www.samsunglions.com/upload/player/A0409_player_img_square.jpg'),
  ('김도환',      'https://www.samsunglions.com/upload/player/A0402_player_img_square(2).png'),
  ('김상준',      'https://www.samsunglions.com/upload/player/A0563_player_img_square(3).jpg'),
  ('류지혁',      'https://www.samsunglions.com/upload/player/A0515_player_img_square(2).png'),
  ('이성규',      'https://www.samsunglions.com/upload/player/A0245_player_img_square(2).jpg'),
  ('원태인',      'https://www.samsunglions.com/upload/player/A0399_player_img_square(2).png'),
  ('김재윤',      'https://www.samsunglions.com/upload/player/A0527_player_img_square.png'),
  ('양창섭',      'https://www.samsunglions.com/upload/player/A0361_player_img_square(2).png'),
  ('이호성',      'https://www.samsunglions.com/upload/player/A0500_player_img_square(2).png')
) AS v(player_name, image_url)
WHERE c.player_name = v.player_name;

-- 확인
SELECT player_name, back_number, image_url IS NOT NULL AS has_image, image_url
FROM public.cheer_songs
ORDER BY has_image, player_name;
