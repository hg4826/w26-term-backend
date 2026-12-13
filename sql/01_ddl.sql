-- =====================================================
-- DDL : 삼성 라이온즈 선수 응원가 테이블 (cheer_songs)
-- =====================================================

-- 삭제하고 다시 구축하고 싶을 때만 주석 해제
-- DROP TABLE IF EXISTS public.cheer_songs;

CREATE TABLE public.cheer_songs (
  id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
  created_at TIMESTAMPTZ DEFAULT NOW() NOT NULL,
  user_id UUID DEFAULT auth.uid() NOT NULL,
  player_name TEXT NOT NULL,
  team TEXT DEFAULT '삼성 라이온즈' NOT NULL,
  player_position TEXT NOT NULL
    CHECK (player_position IN ('투수', '포수', '내야수', '외야수')),
  back_number INT NOT NULL CHECK (back_number >= 0 AND back_number <= 999),
  rating INT NOT NULL CHECK (rating >= 1 AND rating <= 5),
  lyrics TEXT NOT NULL,
  image_url TEXT,
  FOREIGN KEY (user_id) REFERENCES auth.users(id) ON DELETE CASCADE
);

-- 사용자별 최신순 조회 속도 향상을 위한 인덱스
CREATE INDEX IF NOT EXISTS cheer_songs_user_id_created_at_idx
  ON public.cheer_songs (user_id, created_at DESC);

-- RLS(Row Level Security, 행 단위 보안)
-- (프로젝트 생성 시 Enable automatic RLS에 체크했다면 이미 켜져 있음)
ALTER TABLE public.cheer_songs ENABLE ROW LEVEL SECURITY;

-- 인증된 사용자는 자신이 등록한 응원가만 조회(SELECT) 가능
CREATE POLICY "사용자는 자신의 응원가 데이터만 조회할 수 있다."
ON public.cheer_songs
FOR SELECT
TO authenticated
USING (auth.uid() = user_id);

-- 인증된 사용자는 자신의 user_id를 담아서 응원가를 등록(INSERT) 가능
CREATE POLICY "사용자는 새로운 응원가 데이터를 등록할 수 있다."
ON public.cheer_songs
FOR INSERT
TO authenticated
WITH CHECK (auth.uid() = user_id);

-- 인증된 사용자는 자신이 등록한 응원가만 삭제(DELETE) 가능
CREATE POLICY "사용자는 자신의 응원가 데이터만 삭제할 수 있다."
ON public.cheer_songs
FOR DELETE
TO authenticated
USING (auth.uid() = user_id);

-- 인증된 사용자는 자신이 등록한 응원가만 수정(UPDATE) 가능
CREATE POLICY "사용자는 자신의 응원가 데이터만 수정할 수 있다."
ON public.cheer_songs
FOR UPDATE
TO authenticated
USING (auth.uid() = user_id)
WITH CHECK (auth.uid() = user_id);
