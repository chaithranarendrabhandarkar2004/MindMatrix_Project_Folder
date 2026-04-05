export const THEMES = {
  DORAEMON: { 
    name: 'Doraemon', 
    bg: 'bg-blue-500', 
    card: 'bg-blue-600', 
    text: 'text-white', 
    img: 'https://placehold.co/100x100/blue/white?text=D',
    bgImg: 'https://placehold.co/1920x1080/blue/blue'
  },
  SHINCHAN: { 
    name: 'Shinchan', 
    bg: 'bg-red-500', 
    card: 'bg-red-600', 
    text: 'text-white', 
    img: 'https://placehold.co/100x100/red/white?text=S',
    bgImg: 'https://placehold.co/1920x1080/red/red'
  },
  CHOTABHEEM: { 
    name: 'Chhota Bheem', 
    bg: 'bg-orange-500', 
    card: 'bg-orange-600', 
    text: 'text-white', 
    img: 'https://placehold.co/100x100/orange/white?text=C',
    bgImg: 'https://placehold.co/1920x1080/orange/orange'
  },
  TRI_COLOR: {
    name: 'Tri-Color',
    bg: 'bg-gradient-to-br from-blue-100 via-red-100 to-orange-100',
    card: 'bg-gradient-to-br from-blue-400 via-red-400 to-orange-400',
    text: 'text-gray-900',
    img: 'https://picsum.photos/seed/tricolor/100/100',
    bgImg: 'https://picsum.photos/seed/tricolor/1920/1080'
  },
};

export const CHARACTERS = [
  { name: 'Doraemon', img: 'https://picsum.photos/seed/doraemon/100/100' },
  { name: 'Shinchan', img: 'https://picsum.photos/seed/shinchan/100/100' },
  { name: 'Bheem', img: 'https://picsum.photos/seed/bheem/100/100' },
  { name: 'Nobita', img: 'https://picsum.photos/seed/nobita/100/100' },
  { name: 'Shizuka', img: 'https://picsum.photos/seed/shizuka/100/100' },
];
export const COUNTRIES = ['USA', 'UK', 'India', 'Japan', 'Brazil'];

export const getLevelConfig = (level: number) => {
  const pairs = level + 1;
  return {
    pairs,
    gridSize: Math.ceil(Math.sqrt(pairs * 2)),
    reward: level * 10,
    moves: level + 3,
  };
};

export const HINT_COST = 50;
