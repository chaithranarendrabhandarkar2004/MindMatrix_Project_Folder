import { useState, useEffect } from 'react';

export const GameGrid = ({ level, config, onWin, onFail, theme, hintRequested, onCorrectMatch, onWrongMatch }: any) => {
  const [cards, setCards] = useState<any[]>([]);
  const [flipped, setFlipped] = useState<number[]>([]);
  const [matched, setMatched] = useState<number[]>([]);
  const [highlighted, setHighlighted] = useState<number[]>([]);
  const [moves, setMoves] = useState(0);

  useEffect(() => {
    const newCards = Array.from({ length: config.pairs * 2 }, (_, i) => i % config.pairs);
    setCards(newCards.sort(() => Math.random() - 0.5));
    setFlipped([]);
    setMatched([]);
    setHighlighted([]);
    setMoves(0);
  }, [level]);

  useEffect(() => {
    if (hintRequested) {
      const unMatchedIndices = cards.map((_, i) => i).filter(i => !matched.includes(i));
      for (let i = 0; i < unMatchedIndices.length; i++) {
        for (let j = i + 1; j < unMatchedIndices.length; j++) {
          if (cards[unMatchedIndices[i]] === cards[unMatchedIndices[j]]) {
            setHighlighted([unMatchedIndices[i], unMatchedIndices[j]]);
            setTimeout(() => setHighlighted([]), 1000);
            return;
          }
        }
      }
    }
  }, [hintRequested]);

  const handleCardClick = (index: number) => {
    if (flipped.length === 2 || flipped.includes(index) || matched.includes(index) || moves >= config.moves) return;
    
    const newFlipped = [...flipped, index];
    setFlipped(newFlipped);

    if (newFlipped.length === 2) {
      const newMoves = moves + 1;
      setMoves(newMoves);
      if (cards[newFlipped[0]] === cards[newFlipped[1]]) {
        setMatched([...matched, ...newFlipped]);
        setFlipped([]);
        onCorrectMatch();
        if (matched.length + 2 === cards.length) onWin();
      } else {
        onWrongMatch();
        setTimeout(() => {
          setFlipped([]);
          if (newMoves >= config.moves && matched.length + 2 < cards.length) {
            onFail();
          }
        }, 1000);
      }
    }
  };

  return (
    <>
      <p className="mb-4 font-bold">Moves: {moves} / {config.moves}</p>
      <div className={`grid gap-4`} style={{ gridTemplateColumns: `repeat(${config.gridSize}, minmax(0, 1fr))` }}>
        {cards.map((card, index) => (
          <button
            key={index}
            onClick={() => handleCardClick(index)}
            className={`h-24 rounded-xl relative overflow-hidden transition-all duration-300 ${
              flipped.includes(index) || matched.includes(index) || highlighted.includes(index) 
              ? theme.card : 'bg-gradient-to-br from-indigo-500 to-purple-600'
            } ${highlighted.includes(index) ? 'ring-4 ring-yellow-400' : ''}`}
          >
            {/* Static shine effect */}
            <div className="absolute inset-0 bg-gradient-to-tr from-transparent via-white/20 to-transparent"></div>
            {flipped.includes(index) || matched.includes(index) || highlighted.includes(index) ? card : '?'}
          </button>
        ))}
      </div>
    </>
  );
};
