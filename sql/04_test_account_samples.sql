-- =====================================================
-- DML : 시연용 계정(test@test.test) 응원가 표본 추가 + 이미지 URL 교체
-- 2026 시즌 삼성 라이온즈 등록 선수 (김영웅·김지찬은 사용자가 앱에서 직접 등록)
-- 가사는 과제용으로 직접 지은 응원 구호 (실제 구단 공식 응원가 아님)
-- =====================================================

-- 1) 김영웅·김지찬 이미지 URL을 구단 공식 프로필 이미지로 교체
UPDATE public.cheer_songs AS c
SET image_url = v.image_url
FROM (VALUES
  ('김영웅', 'https://www.samsunglions.com/upload/player/A0468_player_img_square(2).png'),
  ('김지찬', 'https://www.samsunglions.com/upload/player/A0428_player_img_square(2).png')
) AS v(player_name, image_url)
WHERE c.player_name = v.player_name
  AND c.user_id = (SELECT id FROM auth.users WHERE email = 'test@test.test');

-- 2) 나머지 등록 선수 14명 응원가 추가
INSERT INTO public.cheer_songs (user_id, player_name, team, player_position, back_number, rating, lyrics, image_url)
SELECT (SELECT id FROM auth.users WHERE email = 'test@test.test'), v.*
FROM (VALUES
  ('이재현',      '삼성 라이온즈', '내야수',  7, 5, '유격수 이재현 날아올라라! 안타 안타 이재현! 사자의 심장 이재현!', 'https://www.samsunglions.com/upload/player/A0466_player_img_square(2).png'),
  ('르윈 디아즈', '삼성 라이온즈', '내야수',  0, 5, '디아즈! 디아즈! 홈런을 날려줘! 라이온즈의 대포 디아즈!',        'https://www.samsunglions.com/upload/player/A0549_player_img_square(2).png'),
  ('원태인',      '삼성 라이온즈', '투수',   18, 5, '원태인! 원태인! 삼진을 잡아라! 대구의 에이스 원태인!',          'https://www.samsunglions.com/upload/player/A0399_player_img_square(2).png'),
  ('강민호',      '삼성 라이온즈', '포수',   47, 4, '안방마님 강민호! 승리를 지켜라! 오오 강민호!',                  'https://www.samsunglions.com/upload/player/A0354_player_img_square(2).png'),
  ('최형우',      '삼성 라이온즈', '외야수', 34, 5, '돌아온 사자 최형우! 해결사 최형우! 한 방을 보여줘!',            'https://www.samsunglions.com/upload/player/A0616_player_img_square(4).jpg'),
  ('김성윤',      '삼성 라이온즈', '외야수', 39, 4, '작은 거인 김성윤! 끝까지 달려라 김성윤!',                       'https://www.samsunglions.com/upload/player/A0326_player_img_square(2).png'),
  ('김재윤',      '삼성 라이온즈', '투수',   62, 4, '마지막 아웃 김재윤! 승리를 잠가라 김재윤!',                     'https://www.samsunglions.com/upload/player/A0527_player_img_square.png'),
  ('박승규',      '삼성 라이온즈', '외야수', 66, 3, '박승규! 박승규! 허슬 플레이 박승규! 오늘도 날아라!',            'https://www.samsunglions.com/upload/player/A0409_player_img_square.jpg'),
  ('김도환',      '삼성 라이온즈', '포수',   24, 3, '김도환 안타! 김도환 안타! 젊은 안방 김도환!',                   'https://www.samsunglions.com/upload/player/A0402_player_img_square(2).png'),
  ('김상준',      '삼성 라이온즈', '내야수', 56, 3, '김상준! 승리를 향해! 사자군단 김상준!',                         'https://www.samsunglions.com/upload/player/A0563_player_img_square(3).jpg'),
  ('류지혁',      '삼성 라이온즈', '내야수', 16, 4, '어디서든 류지혁! 든든한 내야 류지혁! 안타 안타!',               'https://www.samsunglions.com/upload/player/A0515_player_img_square(2).png'),
  ('이성규',      '삼성 라이온즈', '외야수', 13, 3, '힘을 내라 이성규! 담장을 넘겨라 이성규!',                       'https://www.samsunglions.com/upload/player/A0245_player_img_square(2).jpg'),
  ('양창섭',      '삼성 라이온즈', '투수',   42, 3, '양창섭! 오늘도 막아내자! 푸른 마운드 양창섭!',                  'https://www.samsunglions.com/upload/player/A0361_player_img_square(2).png'),
  ('이호성',      '삼성 라이온즈', '투수',    1, 3, '이호성! 이호성! 불펜의 심장 이호성!',                           'https://www.samsunglions.com/upload/player/A0500_player_img_square(2).png')
) AS v(player_name, team, player_position, back_number, rating, lyrics, image_url);

-- 3) 확인
SELECT c.back_number, c.player_name, c.player_position, c.rating, c.image_url
FROM public.cheer_songs c JOIN auth.users u ON u.id = c.user_id
WHERE u.email = 'test@test.test'
ORDER BY c.player_position, c.back_number;
