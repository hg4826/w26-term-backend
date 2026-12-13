-- =====================================================
-- DML : 2026 시즌 삼성 라이온즈 현역 선수 응원가 20건
-- (가사는 과제용으로 직접 지은 응원 구호)
-- gdhong@test.com 10건, kjlim@test.com 10건
-- =====================================================

INSERT INTO public.cheer_songs (user_id, player_name, team, player_position, back_number, rating, lyrics)
VALUES
((SELECT id FROM auth.users WHERE email = 'gdhong@test.com'), '김영웅', '삼성 라이온즈', '내야수', 30, 5, '오오오 김영웅! 삼성의 영웅! 담장 너머로 날려버려라 김영웅!'),
((SELECT id FROM auth.users WHERE email = 'gdhong@test.com'), '이재현', '삼성 라이온즈', '내야수', 7, 5, '유격수 이재현 날아올라라! 안타 안타 이재현! 사자의 심장 이재현!'),
((SELECT id FROM auth.users WHERE email = 'gdhong@test.com'), '김지찬', '삼성 라이온즈', '외야수', 58, 4, '달려라 달려 김지찬! 그라운드를 가르는 번개 김지찬!'),
((SELECT id FROM auth.users WHERE email = 'gdhong@test.com'), '르윈 디아즈', '삼성 라이온즈', '내야수', 0, 5, '디아즈! 디아즈! 홈런을 날려줘! 라이온즈의 대포 디아즈!'),
((SELECT id FROM auth.users WHERE email = 'gdhong@test.com'), '원태인', '삼성 라이온즈', '투수', 18, 5, '원태인! 원태인! 삼진을 잡아라! 대구의 에이스 원태인!'),
((SELECT id FROM auth.users WHERE email = 'gdhong@test.com'), '강민호', '삼성 라이온즈', '포수', 47, 4, '안방마님 강민호! 승리를 지켜라! 오오 강민호!'),
((SELECT id FROM auth.users WHERE email = 'gdhong@test.com'), '최형우', '삼성 라이온즈', '외야수', 34, 5, '돌아온 사자 최형우! 해결사 최형우! 한 방을 보여줘!'),
((SELECT id FROM auth.users WHERE email = 'gdhong@test.com'), '김성윤', '삼성 라이온즈', '외야수', 39, 4, '작은 거인 김성윤! 끝까지 달려라 김성윤!'),
((SELECT id FROM auth.users WHERE email = 'gdhong@test.com'), '김재윤', '삼성 라이온즈', '투수', 62, 4, '마지막 아웃 김재윤! 승리를 잠가라 김재윤!'),
((SELECT id FROM auth.users WHERE email = 'gdhong@test.com'), '박승규', '삼성 라이온즈', '외야수', 66, 3, '박승규! 박승규! 허슬 플레이 박승규! 오늘도 날아라!'),
((SELECT id FROM auth.users WHERE email = 'kjlim@test.com'), '김도환', '삼성 라이온즈', '포수', 24, 3, '김도환 안타! 김도환 안타! 젊은 안방 김도환!'),
((SELECT id FROM auth.users WHERE email = 'kjlim@test.com'), '김상준', '삼성 라이온즈', '내야수', 56, 3, '김상준! 승리를 향해! 사자군단 김상준!'),
((SELECT id FROM auth.users WHERE email = 'kjlim@test.com'), '류지혁', '삼성 라이온즈', '내야수', 16, 4, '어디서든 류지혁! 든든한 내야 류지혁! 안타 안타!'),
((SELECT id FROM auth.users WHERE email = 'kjlim@test.com'), '이성규', '삼성 라이온즈', '외야수', 13, 3, '힘을 내라 이성규! 담장을 넘겨라 이성규!'),
((SELECT id FROM auth.users WHERE email = 'kjlim@test.com'), '크리스 페덱', '삼성 라이온즈', '투수', 59, 4, '페덱! 페덱! 강속구를 던져라! 삼성의 페덱!'),
((SELECT id FROM auth.users WHERE email = 'kjlim@test.com'), '양창섭', '삼성 라이온즈', '투수', 42, 3, '양창섭! 오늘도 막아내자! 푸른 마운드 양창섭!'),
((SELECT id FROM auth.users WHERE email = 'kjlim@test.com'), '이호성', '삼성 라이온즈', '투수', 1, 3, '이호성! 이호성! 불펜의 심장 이호성!'),
((SELECT id FROM auth.users WHERE email = 'kjlim@test.com'), '김영웅', '삼성 라이온즈', '내야수', 30, 4, '김영웅! 홈런! 김영웅! 홈런! 푸른 하늘 위로!'),
((SELECT id FROM auth.users WHERE email = 'kjlim@test.com'), '원태인', '삼성 라이온즈', '투수', 18, 4, '에이스 원태인! 오늘도 완벽투! 원태인!'),
((SELECT id FROM auth.users WHERE email = 'kjlim@test.com'), '르윈 디아즈', '삼성 라이온즈', '내야수', 0, 5, '디아즈 홈런! 디아즈 홈런! 대구를 흔들어라!');

-- 확인용 조회
SELECT back_number, player_name, player_position, rating, lyrics FROM public.cheer_songs ORDER BY created_at DESC;
SELECT COUNT(*) FROM public.cheer_songs;
